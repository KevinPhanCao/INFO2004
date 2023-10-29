package com.example.backend.service.impl;

import com.example.backend.controller.model.event.EventSearchRequest;
import com.example.backend.entity.Event;
import com.example.backend.entity.EventCategory;
import com.example.backend.entity.Follow;
import com.example.backend.entity.specification.EventSpecification;
import com.example.backend.repository.CategoryRepository;
import com.example.backend.repository.EventRepository;
import com.example.backend.repository.FollowRepository;
import com.example.backend.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.example.backend.util.RichText.sanitizeHTML;
import static com.example.backend.util.SavePictureToLocal.saveFileToStorage;

@Service
public class EventServiceImpl implements EventService {
    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private FollowRepository followRepository;

    public Page<Event> findAll(Event example, Pageable pageable) {
        return eventRepository.findAll(Example.of(example), pageable);
    }

    public Page<Event> findByKeywordContainsOrderByStartTimeDesc(String keyword, Pageable pageable) {
        return eventRepository.findByKeywordContainsOrderByStartTimeDesc(keyword, pageable);
    }

    public Event save(Event event) {

        return eventRepository.save(event);
    }

    public Optional<Event> findById(Long id) {
        return eventRepository.findById(id);
    }

    public void deleteById(Long id) {
        eventRepository.deleteById(id);
    }

    /*
    * Latest Events on home page
    * */
    @Override
    public List<List<Event>> findLatestEvents(List<String> categorylsName) {
        List<Long> categoriesId = new ArrayList<>();
        for(String name: categorylsName){
            EventCategory category = categoryRepository.findByName(name);
            categoriesId.add(category.getId());
        }
        System.out.println(categoriesId);
        return categoriesId.stream().map(eventRepository::findTop3ByCategoryOrderByStartTimeDesc).collect(Collectors.toList());
    }

    /*
    * 搜索事件
    * */
    @Override
    public List<Event> search(EventSearchRequest searchRequest) {
        Specification<Event> spec = Specification.where(null);

        if (searchRequest.getSearchWords() != null) {
            spec = spec.and(EventSpecification.hasSearchWords(searchRequest.getSearchWords()));
        }

        if (searchRequest.getCategoryls() != null && !searchRequest.getCategoryls().isEmpty()) {
            spec = spec.and(EventSpecification.inCategories(searchRequest.getCategoryls()));
        }

        if (searchRequest.getStartTime() != null && searchRequest.getEndTime() != null) {
            spec = spec.and(EventSpecification.betweenTimestamps(searchRequest.getStartTime(), searchRequest.getEndTime()));
        }

        return eventRepository.findAll(spec);

    }



    @Override
    public Page<Event> findAllByOrderByParticipationsSizeDesc(Pageable pageable) {
        return eventRepository.findAllByOrderByParticipationsSizeDesc(pageable);
    }
    @Override
    public String setRichTxt(String txtIn){
        return sanitizeHTML(txtIn);
    }
    @Override
    public String uploadPicture(Long eventId, MultipartFile file) throws Exception {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }
        if (file.getSize() > 2 * 1024 * 1024) {  // 2 MB
            throw new IllegalArgumentException("File size exceeds 2MB");
        }
        String contentType = file.getContentType();
        if (contentType == null || !(contentType.equals("image/jpeg") || contentType.equals("image/png"))) {
            throw new IllegalArgumentException("Only JPG and PNG images are allowed");
        }
        String pictureUrl = saveFileToStorage(file, eventId.toString());
        return pictureUrl;
    }

    @Override
    public List<Event> recommendEvents(Long userId) {
        List<Follow> follows = followRepository.findAllByFollower_Id(userId);
        List<Long> publishersId = new ArrayList<>();
        List<Event> res = new ArrayList<>();
        for(Follow follow:follows){
            publishersId.add(follow.getFollowed().getId());
        }
        for(Long publisherId: publishersId){
            List<Event> allByUser_id = eventRepository.findAllByUser_IdOrderByIdDesc(publisherId);
            res.addAll(allByUser_id);
        }
        return res;
    }
}
