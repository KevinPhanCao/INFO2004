package com.example.backend.service.impl;

import com.example.backend.constant.ParticipationStatus;
import com.example.backend.entity.Event;
import com.example.backend.entity.Participation;
import com.example.backend.entity.User;
import com.example.backend.entity.converter.ParticipationStatusConverter;
import com.example.backend.repository.EventRepository;
import com.example.backend.repository.ParticipationRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.service.ParticipationService;
import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParticipationServiceImpl implements ParticipationService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private ParticipationRepository participationRepository;

    @Autowired
    private UserRepository userRepository;


    @Override
    public boolean participation(User user, Long eventId) {
        Optional<Participation> res = participationRepository.findByEvent_IdAndUser_Id(user.getId(), eventId);
        if(res.isPresent()){
            System.out.println(res.get().getId());
            return false;
        }
        Optional<Event> optionalEvent = eventRepository.findById(eventId);
        if (optionalEvent.isPresent()) {
            Event event = optionalEvent.get();
            Participation participation = new Participation();
            participation.setUser(user);
            participation.setEvent(event);
            participation.setStatus(ParticipationStatus.PENDING);
            participationRepository.save(participation);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public List<Participation> findParticipations(User user, String status) {
        ParticipationStatusConverter converter = new ParticipationStatusConverter();
        System.out.println(status);
        if(status==null || status.equals("")) {
            return participationRepository.findAllByUser_Id(user.getId());
        }
        else {
            return participationRepository.findAllByUser_IdAndStatus(user.getId(), converter.convertToEntityAttribute(status));
        }
    }

    @Override
    public void updateStatus(String status,Long eventId, Long userId) {
        Participation participation = participationRepository.findByEvent_IdAndUser_Id(eventId,userId).get();
        ParticipationStatusConverter converter = new ParticipationStatusConverter();
        participation.setStatus(converter.convertToEntityAttribute(status));
        participationRepository.save(participation);
    }

    @Override
    public boolean isParticipated(Long userId, Long eventId) {
        Optional<Participation> byEvent_idAndUser_id = participationRepository.findByEvent_IdAndUser_Id(eventId, userId);
        if(byEvent_idAndUser_id.isPresent())
            return true;
        else
            return false;
    }


}
