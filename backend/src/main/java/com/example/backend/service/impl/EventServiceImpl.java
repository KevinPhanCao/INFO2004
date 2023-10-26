package com.example.backend.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.example.backend.entity.Category;
import com.example.backend.repository.CategoryRepository;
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

    @Autowired
    private CategoryRepository categoryRepository;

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
    public List<List<Event>> findLatestEvents() {
        List<Long> categoriesId = categoryRepository.findAllCategories();
        return categoriesId.stream().map(eventRepository::findTop3ByCategoryOrderByStartTimeDesc).collect(Collectors.toList());
    }

    @Override
    public Page<Event> findAllByOrderByParticipationsSizeDesc(Pageable pageable) {
        return eventRepository.findAllByOrderByParticipationsSizeDesc(pageable);
    }
    @Override
    public String setRichTxt(String txtIn){


    }
}
