package com.example.backend.controller;

import com.example.backend.entity.Event;
import com.example.backend.entity.Participation;
import com.example.backend.repository.ParticipationRepository;
import com.example.backend.service.ParticipationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/analyze")
public class analyzeController {

    @Autowired
    private ParticipationRepository participationRepository;

    /*
    * 获取性别比例
    * */
    @GetMapping("/sexRatio")
    public int[] getSexRatio(Long eventId){
        //先通过event 去 participation 拿到user id，拿到每个user的性别人数。
        List<Participation> participations = participationRepository.findAllByEvent_Id(eventId);
        int[] res = new int[3];
        for(Participation participation: participations){
            if(participation.getUser().getSex()==0)
                res[2]++;
            else {
                if (participation.getUser().getSex() == 1)
                    res[0]++;
                else
                    res[1]++;
            }
        }
        return res;

    }

    /*
    * 获取年龄区间
    * */
    @GetMapping("/ageRatio")
    public int[] getAgeRatio(Long eventId){
        List<Participation> participations = participationRepository.findAllByEvent_Id(eventId);
        int[] res = new int[4];
        for(Participation participation: participations){
            int age = Period.between(participation.getUser().getBirth().toLocalDate(), LocalDate.now()).getYears();
            if(age>=10 && age<20)
                res[0]++;
            else if(age>=20 && age<30)
                res[1]++;
            else if(age>=30 && age<50)
                res[2]++;
            else
                res[3]++;
        }
        return res;
    }
}
