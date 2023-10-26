package com.example.backend.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import javax.validation.Valid;


import com.example.backend.entity.EventCategory;
import com.example.backend.exception.BackendException;
import com.example.backend.exception.ErrorEnum;
import com.example.backend.repository.CategoryRepository;

import com.example.backend.repository.EventRepository;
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
import com.example.backend.controller.model.EventRequestVO;
import com.example.backend.controller.model.EventResponseVO;
import com.example.backend.entity.Comment;
import com.example.backend.entity.Event;
import com.example.backend.security.user.User;
import com.example.backend.service.CommentService;
import com.example.backend.service.EventService;
import com.example.backend.service.GoogleMapService;

import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.web.multipart.MultipartFile;

import static com.example.backend.util.RichText.sanitizeHTML;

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

    @GetMapping()
    public EventResponseVO findEvent(Long eventId){
        Optional<Event> byId = eventRepository.findById(eventId);
        if(byId.isPresent()){
            EventResponseVO responseVO = new EventResponseVO();
            BeanUtils.copyProperties(byId.get(),responseVO);
            //这里需要处理event的图片
            responseVO.setCategoryName(byId.get().getCategory().getName());
            responseVO.setNumParticipation(byId.get().getParticipations().size());
            return responseVO;
        }
        else {
            throw new BackendException(ErrorEnum.ERROR, "no such event");
        }
    }

    @PostMapping("/events")
    public ResponseEntity<EventResponseVO> createEvent(@Parameter(hidden = true) User user, @Valid @RequestBody EventRequestVO requestVO) {
        Event event = new Event();
        BeanUtils.copyProperties(requestVO, event);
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
        event.setUser(user.getUser());
        if(requestVO.getCategoryId()!=null){
            String placeId = googleMapService.getPlaceIdByAddress(requestVO.getLocation());
            if (placeId != null){
                PlaceDetails placeDetails = googleMapService.getPlaceDetails(placeId);
                if (placeDetails != null) {
                    event.setLatitude(placeDetails.geometry.location.lat);
                    event.setLongitude(placeDetails.geometry.location.lng);
                }
            }
            EventCategory category = categoryRepository.findById(requestVO.getCategoryId()).get();
            event.setCategory(category);
        }
        event.setStartTime(requestVO.getStartTime().toLocalDateTime());
        event.setEndTime(requestVO.getEndTime().toLocalDateTime());
        //处理publisher

        eventService.save(event);
        Event savedEvent = eventService.save(event);
        EventResponseVO responseVO = new EventResponseVO();
        BeanUtils.copyProperties(savedEvent, responseVO);
        return ResponseEntity.ok(responseVO);
    }

    @PutMapping("/events/{id}")
    public void saveEvent(@PathVariable Long id, @Valid @RequestBody EventRequestVO requestVO) {
        eventService.findById(id).ifPresent(event -> {
            BeanUtils.copyProperties(requestVO, event);
            eventService.save(event);
        });
    }

    @DeleteMapping("/events/{id}")
    public void deleteEvent(@PathVariable Long id) {
        eventService.deleteById(id);
    }

    @GetMapping("/events/{id}/comments")
    public List<CommentResponseVO> getComment(@PathVariable Long id) {
        List<CommentResponseVO> responseVOs = new ArrayList<>();
        eventService.findById(id).ifPresent(event -> {
            Set<Comment> comments = event.getComments();
            comments.forEach(comment -> {
                CommentResponseVO responseVO = new CommentResponseVO();
                BeanUtils.copyProperties(comment, responseVO);
                responseVO.setEmail(comment.getUser().getEmail());
                responseVO.setFirstName(comment.getUser().getFirstName());
                responseVO.setLastName(comment.getUser().getLastName());
                responseVOs.add(responseVO);
            });
        });
        return responseVOs;
    }

    @PostMapping("/events/{id}/comments")
    public void createComment(@Parameter(hidden = true) User user, @PathVariable Long id,
            @Valid @RequestBody CommentRequestVO requestVO) {
        eventService.findById(id).ifPresent(event -> {
            Comment comment = new Comment();
            BeanUtils.copyProperties(requestVO, comment);
            comment.setTimestamp(LocalDateTime.now());
            comment.setEvent(event);
            comment.setUser(user.getUser());
            commentService.save(comment);
        });
    }


    @GetMapping("/latestEvents")
    public List<List<EventResponseVO>> latestEvents(){
        List<List<Event>> latestEvents = eventService.findLatestEvents();

        return latestEvents.stream()
                .map(list ->
                        list.stream()
                                .map(event -> {
                                    EventResponseVO responseVO = new EventResponseVO();
                                    BeanUtils.copyProperties(event, responseVO);
                                    if (event.getCategory() != null) {
                                        responseVO.setCategoryName(event.getCategory().getName());
                                    }
                                    return responseVO;
                                })
                                .collect(Collectors.toList()) // 将流重新收集为列表
                )
                .collect(Collectors.toList());  // 将外层流重新收集为列表
    }

    @GetMapping("/trendingEvents")
    public List<List<EventResponseVO>> getTrendingEvents() {
        List<List<EventResponseVO>> res = new ArrayList<>();
        Pageable pageable = PageRequest.of(0, 16);
        Page<Event> events = eventService.findAllByOrderByParticipationsSizeDesc(pageable);
        int count = 0;
        for (Event event : events) {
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

    @PostMapping("/search")
    public List<EventResponseVO> search(){
        return null;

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
