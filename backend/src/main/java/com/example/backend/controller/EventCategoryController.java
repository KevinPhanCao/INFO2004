package com.example.backend.controller;

import com.example.backend.controller.model.CategoryRequestV0;
import com.example.backend.controller.model.EventRequestVO;
import com.example.backend.entity.Category;
import com.example.backend.entity.EventCategory;
import com.example.backend.repository.CategoryRepository;
import com.example.backend.security.user.User;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/category")
public class EventCategoryController {

    @Autowired
    private CategoryRepository categoryRepository;

    /*
    * create event category
    * */
    @PostMapping()
    public void createCategory( @RequestBody CategoryRequestV0 requestVO){
        EventCategory category = new EventCategory();
        BeanUtils.copyProperties(requestVO, category);
        if(requestVO.getParentCategoryId()!=null){
            EventCategory parent = categoryRepository.findById(requestVO.getParentCategoryId()).get();
            category.setParentCategory(parent);
        }
        categoryRepository.save(category);
    }

    /*
    * get category
    * */
    @GetMapping
    public List<String> getCategory(){
        List<EventCategory> all = categoryRepository.findAll();
        List<String> res = new ArrayList<>();
        for(EventCategory category: all){
            res.add(category.getName());
        }
        return res;
    }


}
