package com.example.backend.controller;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import javax.validation.Valid;


import com.example.backend.controller.model.event.EventSearchRequest;
import com.example.backend.controller.model.event.LatestEvent;
import com.example.backend.entity.EventCategory;
import com.example.backend.entity.Participation;
import com.example.backend.exception.BackendException;
import com.example.backend.exception.ErrorEnum;
import com.example.backend.repository.CategoryRepository;

import com.example.backend.repository.EventRepository;
import com.example.backend.repository.ParticipationRepository;
import com.example.backend.service.ParticipationService;
import com.google.maps.model.PlaceDetails;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.controller.model.CommentRequestVO;
import com.example.backend.controller.model.CommentResponseVO;
import com.example.backend.controller.model.event.EventRequestVO;
import com.example.backend.controller.model.event.EventResponseVO;
import com.example.backend.entity.Comment;
import com.example.backend.entity.Event;
import com.example.backend.security.user.User;
import com.example.backend.service.CommentService;
import com.example.backend.service.EventService;
import com.example.backend.service.GoogleMapService;

import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.web.multipart.MultipartFile;

import static com.example.backend.util.RichText.sanitizeHTML;
import static com.example.backend.util.SavePictureToLocal.*;

@RestController
@RequestMapping("/event")
public class EventController {
    @Autowired
    private EventService eventService;
    @Autowired
    private CommentService commentService;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private GoogleMapService googleMapService;
    @Autowired
    private EventRepository eventRepository;
    @Autowired
    private ParticipationService participationService;
    @Autowired
    private ParticipationRepository participationRepository;

    //暂时无用
    @GetMapping("/events")
    public Page<EventResponseVO> findAllEvents(@RequestParam String keyword, Pageable pageable) {
        Page<Event> events = eventService.findByKeywordContainsOrderByStartTimeDesc(keyword, pageable);
        return events.map(event -> {
            EventResponseVO responseVO = new EventResponseVO();
            BeanUtils.copyProperties(event, responseVO);
            if (event.getCategory() != null) {
                responseVO.setCategoryName(event.getCategory().getName());
            }
            return responseVO;
        });
    }

    /*
    * 得到event信息,测试成功10月26日晚10点
    * */
    @GetMapping()
    public EventResponseVO findEvent(Long eventId){
        return eventRepository.findById(eventId)
                .map(event -> {
                    EventResponseVO responseVO = new EventResponseVO();
                    BeanUtils.copyProperties(event, responseVO);
                    //这里需要处理event的图片和经纬度吗？还是直接数据库属性传上去就可以
                    if(event.getCategory()!=null)
                        responseVO.setCategoryName(event.getCategory().getName());
                    responseVO.setNumParticipation(event.getParticipations().size());

                    //个人发布的
                    if(event.getUser().getOrganization()==null){
                        responseVO.setPublisherName(event.getUser().getFirstName()+" "+event.getUser().getLastName());
                        responseVO.setPublisherId(event.getUser().getId());
                    }
                    else {//组织发布
                        responseVO.setPublisherName(event.getUser().getOrganization().getName());
                        responseVO.setPublisherId(event.getUser().getOrganization().getId());
                    }
                    responseVO.setPublisherAvatar(event.getUser().getAvatar());
                    if(event.getEndTime().isBefore(LocalDateTime.now()))
                        responseVO.setValid(false);
                    else
                        responseVO.setValid(true);
                    return responseVO;
                })
                .orElseThrow(() -> new BackendException(ErrorEnum.ERROR, "no such event"));
    }
    /*
    * 显然有待 负责图片的哥们来修改
    * */
    @PostMapping("/events")
    public ResponseEntity<EventResponseVO> createEvent(@Parameter(hidden = true) User user, @Valid @RequestBody EventRequestVO requestVO) throws IOException {
        //should be ==, Use != to test
        if(user.getUser().getOrganization()!=null){
            if(eventRepository.findAllByUser_Id(user.getUser().getId()).size()>2)
                throw new BackendException(ErrorEnum.ERROR,"individual can only publish one activity");
        }
        Event event = new Event();
        BeanUtils.copyProperties(requestVO, event);
        event.setPicture("EventCoverUploads/default.png");
//        if (requestVO.getPictureFile() != null && !requestVO.getName().isEmpty()) {
//            try {
//                event.setPicture(saveCoverFileToStorage(requestVO.getPictureFile(),requestVO.getName()));
//            } catch (NullPointerException e) {
//                throw new NullPointerException("Error saving the cover file to storage.");
//            }
//        }
        String descriptionWithImages = requestVO.getDescription();
        if (requestVO.getImageUrls() != null) {
            for (String imageUrl : requestVO.getImageUrls()) {
                if (descriptionWithImages.contains("[img]")) {
                    descriptionWithImages = descriptionWithImages.replaceFirst("\\[img\\]", "<img src=\"" + imageUrl + "\" alt=\"Uploaded image\" />");
                } else {
                    break; // No more [img] tags left in the description
                }
            }
        }
        requestVO.setDescription(sanitizeHTML(descriptionWithImages));
        String placeId = googleMapService.getPlaceIdByAddress(requestVO.getLocation());
        if (placeId != null){
            PlaceDetails placeDetails = googleMapService.getPlaceDetails(placeId);
            if (placeDetails != null) {
                event.setLatitude(placeDetails.geometry.location.lat);
                event.setLongitude(placeDetails.geometry.location.lng);
            }
        }
        if(requestVO.getCategoryId()!=null){

            EventCategory category = categoryRepository.findById(requestVO.getCategoryId()).orElseThrow(() -> new BackendException(ErrorEnum.ERROR, "No such category"));
            event.setCategory(category);
        }
        event.setStartTime(requestVO.getStartTime().toLocalDateTime());
        event.setEndTime(requestVO.getEndTime().toLocalDateTime());
        //处理publisher
        event.setUser(user.getUser());
        eventService.save(event);
        Event savedEvent = eventService.save(event);
        EventResponseVO responseVO = new EventResponseVO();
        BeanUtils.copyProperties(savedEvent, responseVO);
        return ResponseEntity.ok(responseVO);
    }

    @PutMapping("/upload-cover")
    public ResponseEntity<String> uploadCover(@RequestParam("file") MultipartFile file) {
        try {
            String coverURL = saveCoverFileToStorage(file);
            return ResponseEntity.ok(coverURL);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @PostMapping("/upload-richtxt")
    public ResponseEntity<String> uploadRichTxt(@RequestParam("richText") String richText) {
        try {
            String processedText = saveRichTxt(richText);
            return ResponseEntity.ok(processedText);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error processing the rich text.");
        }
    }
    /*
    *修改event方法，10月26日晚测试成功
    * */
    @PutMapping("/events")
    public void saveEvent(@Parameter(hidden = true) User user,Long id, @Valid @RequestBody EventRequestVO requestVO) {
        eventService.findById(id).ifPresent(event -> {
            BeanUtils.copyProperties(requestVO, event);
            event.setStartTime(requestVO.getStartTime().toLocalDateTime());
            event.setEndTime(requestVO.getEndTime().toLocalDateTime());
            event.setUser(user.getUser());
            if(requestVO.getCategoryId()!=null){
                Optional<EventCategory> byId = categoryRepository.findById(requestVO.getCategoryId());
                if(byId.isPresent())
                    event.setCategory(byId.get());
                else
                    throw new BackendException(ErrorEnum.ERROR,"no such category Id");
            }
            // 处理图片，经纬度等
            eventService.save(event);
        });
    }

    /*
    * 删除活动，测试10月26日晚，成功
    * */
    @DeleteMapping("/events")
    public void deleteEvent( Long id) {
        eventService.deleteById(id);
    }

    /*
    * 获取事件的评论. 10月27日晚，测试成功
    * */
    @GetMapping("/events/comments")
    public List<CommentResponseVO> getComment(Long id) {
        List<CommentResponseVO> responseVOs = new ArrayList<>();
        eventService.findById(id).ifPresent(event -> {
            Set<Comment> comments = event.getComments();
            comments.forEach(comment -> {
                CommentResponseVO responseVO = new CommentResponseVO();
                BeanUtils.copyProperties(comment, responseVO);
                responseVO.setEmail(comment.getUser().getEmail());
                responseVO.setFirstName(comment.getUser().getFirstName());
                responseVO.setLastName(comment.getUser().getLastName());
                responseVO.setAvatar(comment.getUser().getAvatar());
                responseVOs.add(responseVO);
            });
        });
        return responseVOs;
    }


    /*
    * 发表评论,10月26日晚测试成功
    * */
    @PostMapping("/events/comments")
    public void createComment(@Parameter(hidden = true) User user,
            @Valid @RequestBody CommentRequestVO requestVO) {
        eventService.findById(requestVO.getEventId()).ifPresent(event -> {
            Comment comment = new Comment();
            BeanUtils.copyProperties(requestVO, comment);
            comment.setTimestamp(LocalDateTime.now());
            comment.setEvent(event);
            comment.setUser(user.getUser());
            commentService.save(comment);
        });
    }


    /*
    * 返回每个类别，最新的3个活动
    * */
    @PostMapping("/latestEvents")
    public List<List<EventResponseVO>> latestEvents(@RequestBody LatestEvent request){

        List<List<Event>> latestEvents = eventService.findLatestEvents(request.getCategorylsName());

        return latestEvents.stream()
                .map(list ->
                        list.stream()
                                .map(event -> {
                                    EventResponseVO responseVO = new EventResponseVO();
                                    BeanUtils.copyProperties(event, responseVO);
                                    responseVO.setNumParticipation(event.getParticipations().size());
                                    if (event.getCategory() != null) {
                                        responseVO.setCategoryName(event.getCategory().getName());
                                    }
                                    return responseVO;
                                })
                                .collect(Collectors.toList()) // 将流重新收集为列表
                )
                .collect(Collectors.toList());  // 将外层流重新收集为列表
    }

    /*
    * 返回参与人数最多的活动，所谓的热门活动.10月27日下午测试成功，返回4*4的event
    * */
    @GetMapping("/trendingEvents")
    public List<List<EventResponseVO>> getTrendingEvents() {
        List<List<EventResponseVO>> res = new ArrayList<>();
        res.add(new ArrayList<>());
        res.add(new ArrayList<>());
        res.add(new ArrayList<>());
        res.add(new ArrayList<>());
        Pageable pageable = PageRequest.of(0, 16);
        Page<Event> events = eventService.findAllByOrderByParticipationsSizeDesc(pageable);
        System.out.println(events.getTotalElements());
        int count = 0;
        for (Event event : events.getContent()) {
            EventResponseVO responseVO = new EventResponseVO();
            BeanUtils.copyProperties(event, responseVO);
            responseVO.setNumParticipation(event.getParticipations().size());
            if (event.getCategory() != null) {
                responseVO.setCategoryName(event.getCategory().getName());
            }
            int group = count / 4;
            res.get(group).add(responseVO);
            count++;
        }
        return res;
    }

    @PostMapping("/eventsMap")
    public void showMap(@Parameter(hidden = true) User user, @Valid @RequestBody EventRequestVO requestVO) {
        Event event = new Event();
        BeanUtils.copyProperties(requestVO, event);
        event.setUser(user.getUser());

        // Suppose the request contains an address or place name
        PlaceDetails placeDetails = googleMapService.getPlaceDetails(requestVO.getLocation());
        if (placeDetails != null) {
            // Store the latitude and longitude or other location details
            event.setLatitude(placeDetails.geometry.location.lat);
            event.setLongitude(placeDetails.geometry.location.lng);
        }

        eventService.save(event);

    }
    @PostMapping("/getPlaceId")
    public ResponseEntity<String> getPlaceIdFromAddress(@RequestBody String address) {
        String placeId = googleMapService.getPlaceIdByAddress(address);
        if (placeId != null) {
            return ResponseEntity.ok(placeId);
        } else {
            return ResponseEntity.badRequest().body("No placeId found for the given address.");
        }
    }

    /*
    * 搜索event,，10月27日晚测试完成
    * */
    @PostMapping("/search")
    public List<EventResponseVO> search(@RequestBody EventSearchRequest eventSearchRequest){
        List<Event> searchRes = eventService.search(eventSearchRequest);
        List<EventResponseVO> res = new ArrayList<>();
        for(Event event: searchRes){
            EventResponseVO eventResponseVO = new EventResponseVO();
            BeanUtils.copyProperties(event,eventResponseVO);
            if(event.getCategory()!=null)
                eventResponseVO.setCategoryName(event.getCategory().getName());
            eventResponseVO.setNumParticipation(event.getParticipations().size());
            //个人发布的
            if(event.getUser().getOrganization()==null){
                eventResponseVO.setPublisherName(event.getUser().getFirstName()+" "+event.getUser().getLastName());
                eventResponseVO.setPublisherId(event.getUser().getId());
            }
            else {//组织发布
                eventResponseVO.setPublisherName(event.getUser().getOrganization().getName());
                eventResponseVO.setPublisherId(event.getUser().getOrganization().getId());
            }
            eventResponseVO.setPublisherAvatar(event.getUser().getAvatar());
            res.add(eventResponseVO);
        }
        return res;
    }

    /*
    * 推荐一些event，找到那些用户关注的人或者组织发布的活动
    * */
    @GetMapping("/recommend")
    public List<EventResponseVO> recommendEvents(@Parameter(hidden = true) User user){
        List<Event> recommendls = eventService.recommendEvents(user.getUser().getId());
        List<EventResponseVO> res  = new ArrayList<>();
        for(Event event: recommendls){
            EventResponseVO eventResponseVO = new EventResponseVO();
            BeanUtils.copyProperties(event,eventResponseVO);
            if(event.getCategory()!=null)
                eventResponseVO.setCategoryName(event.getCategory().getName());
            eventResponseVO.setNumParticipation(event.getParticipations().size());
            //个人发布的
            if(event.getUser().getOrganization()==null){
                eventResponseVO.setPublisherName(event.getUser().getFirstName()+" "+event.getUser().getLastName());
                eventResponseVO.setPublisherId(event.getUser().getId());
            }
            else {//组织发布
                eventResponseVO.setPublisherName(event.getUser().getOrganization().getName());
                eventResponseVO.setPublisherId(event.getUser().getOrganization().getId());
            }
            eventResponseVO.setPublisherAvatar(event.getUser().getAvatar());
            res.add(eventResponseVO);
        }
        return res;
    }

    /*
    * 根据发布者获取活动信息
    * */
    @GetMapping("/byPublisher")
    public List<EventResponseVO> getByPublisher(Long publisherId){
        List<Event> allByUser_id = eventRepository.findAllByUser_Id(publisherId);
        List<EventResponseVO> res  = new ArrayList<>();
        for(Event event: allByUser_id){
            EventResponseVO eventResponseVO = new EventResponseVO();
            BeanUtils.copyProperties(event,eventResponseVO);
            if(event.getCategory()!=null)
                eventResponseVO.setCategoryName(event.getCategory().getName());
            eventResponseVO.setNumParticipation(event.getParticipations().size());
            //个人发布的
            if(event.getUser().getOrganization()==null){
                eventResponseVO.setPublisherName(event.getUser().getFirstName()+" "+event.getUser().getLastName());
                eventResponseVO.setPublisherId(event.getUser().getId());
            }
            else {//组织发布
                eventResponseVO.setPublisherName(event.getUser().getOrganization().getName());
                eventResponseVO.setPublisherId(event.getUser().getOrganization().getId());
            }
            eventResponseVO.setPublisherAvatar(event.getUser().getAvatar());
            res.add(eventResponseVO);
        }
        return res;
    }


    @GetMapping("/myParticipate")
    public List<EventResponseVO> getMyParticipate(@Parameter(hidden = true) User user){
        List<Participation> allByUser_id = participationRepository.findAllByUser_Id(user.getUser().getId());
        List<Event> events = new ArrayList<>();
        for(Participation participation: allByUser_id){
            Optional<Event> byId = eventRepository.findById(participation.getEvent().getId());
            if (byId.isPresent())
                events.add(byId.get());
        }
        List<EventResponseVO> res = new ArrayList<>();
        for(Event event: events){
            EventResponseVO eventResponseVO = new EventResponseVO();
            BeanUtils.copyProperties(event,eventResponseVO);
            if(event.getCategory()!=null)
                eventResponseVO.setCategoryName(event.getCategory().getName());
            eventResponseVO.setNumParticipation(event.getParticipations().size());
            //个人发布的
            if(event.getUser().getOrganization()==null){
                eventResponseVO.setPublisherName(event.getUser().getFirstName()+" "+event.getUser().getLastName());
                eventResponseVO.setPublisherId(event.getUser().getId());
            }
            else {//组织发布
                eventResponseVO.setPublisherName(event.getUser().getOrganization().getName());
                eventResponseVO.setPublisherId(event.getUser().getOrganization().getId());
            }
            eventResponseVO.setPublisherAvatar(event.getUser().getAvatar());
            res.add(eventResponseVO);
        }
        return res;
    }

    @PostMapping("/uploadImage")
    public ResponseEntity<String> uploadImage(@RequestParam("eventId") Long eventId, @RequestParam("image") MultipartFile file) {
        try {
            String pictureUrl = eventService.uploadPicture(eventId, file);
            return ResponseEntity.ok(pictureUrl);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}
