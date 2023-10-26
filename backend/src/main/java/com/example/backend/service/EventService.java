package com.example.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.backend.entity.Event;

public interface EventService {

    Page<Event> findAll(Event example, Pageable pageable);

    Page<Event> findByKeywordContainsOrderByStartTimeDesc(String keyword, Pageable pageable);

    Event save(Event event);

    Optional<Event> findById(Long id);

    void deleteById(Long id);

    List<List<Event>> findLatestEvents();

    Page<Event> findAllByOrderByParticipationsSizeDesc(Pageable pageable);
    //String setRichTxt(String richTxt);
}
