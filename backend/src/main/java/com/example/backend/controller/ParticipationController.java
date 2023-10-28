package com.example.backend.controller;

import com.example.backend.controller.model.event.EventResponseVO;
import com.example.backend.controller.model.ParticipationResponseV0;
import com.example.backend.entity.Participation;
import com.example.backend.entity.converter.ParticipationStatusConverter;
import com.example.backend.exception.BackendException;
import com.example.backend.exception.ErrorEnum;
import com.example.backend.repository.ParticipationRepository;
import com.example.backend.service.ParticipationService;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/participation")

public class ParticipationController {

    @Autowired
    private ParticipationService participationService;

    @Autowired
    private ParticipationRepository participationRepository;

    @GetMapping("/insert")
    public void participation(@Parameter(hidden = true) com.example.backend.security.user.User user, @RequestParam Long eventId){
        if(!participationService.participation(user.getUser(),eventId))
            throw new BackendException(ErrorEnum.ERROR, "participation failed");
    }

    /*
    * 找到所有这个用户的有关的参与
    * */
    @GetMapping
    public List<ParticipationResponseV0> findParticipations(@Parameter(hidden = true) com.example.backend.security.user.User user,@RequestParam(required = false) String status){
        List<Participation> participations = participationService.findParticipations(user.getUser(),status);
        return participations.stream().map(participation -> {
            ParticipationResponseV0 responseV0 = new ParticipationResponseV0();
            BeanUtils.copyProperties(participation,responseV0);
            responseV0.setUserId(participation.getUser().getId());
            ParticipationStatusConverter converter = new ParticipationStatusConverter();
            responseV0.setStatus(converter.convertToDatabaseColumn(participation.getStatus()));
            EventResponseVO eventResponseVO = new EventResponseVO();
            BeanUtils.copyProperties(participation.getEvent(),eventResponseVO);
            if (participation.getEvent().getCategory() != null) {
                eventResponseVO.setCategoryName(participation.getEvent().getCategory().getName());
            }
            responseV0.setResponseVO(eventResponseVO);
            return responseV0;
        }).collect(Collectors.toList());
    }

    @GetMapping("update")
    public void updateStatus(String status,Long eventId,@Parameter(hidden = true) com.example.backend.security.user.User user ){
        participationService.updateStatus(status,eventId,user.getUser().getId());
    }


    @GetMapping("/remove")
    public void removeParticipation(@Parameter(hidden = true) com.example.backend.security.user.User user,Long eventId){
        participationRepository.deleteByUser_IdAndEvent_Id(user.getUser().getId(),eventId);
    }

    @GetMapping("/is")
    public boolean isParticipation(Long userId, Long eventId){
        return participationService.isParticipated(userId,eventId);
    }


}
