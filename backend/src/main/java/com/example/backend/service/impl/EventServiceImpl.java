package com.example.backend.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.backend.entity.Event;
import com.example.backend.repository.EventRepository;
import com.example.backend.service.EventService;

@Service
public class EventServiceImpl implements EventService {
    @Autowired
    private EventRepository eventRepository;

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
}
