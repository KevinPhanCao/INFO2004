package com.example.backend.service;

import java.util.List;
import java.util.Optional;

import com.example.backend.controller.model.event.EventSearchRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.backend.entity.Event;
import org.springframework.web.multipart.MultipartFile;

public interface EventService {

    Page<Event> findAll(Event example, Pageable pageable);

    Page<Event> findByKeywordContainsOrderByStartTimeDesc(String keyword, Pageable pageable);

    Event save(Event event);

    Optional<Event> findById(Long id);

    void deleteById(Long id);

    List<List<Event>> findLatestEvents(List<String> categorylsName);

    List<Event> search(EventSearchRequest searchRequest);

    Page<Event> findAllByOrderByParticipationsSizeDesc(Pageable pageable);
    String setRichTxt(String richTxt);
    String uploadPicture(Long eventId, MultipartFile file) throws Exception;
    List<Event> recommendEvents(Long userId);
}
