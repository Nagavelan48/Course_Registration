package com.example.Course.Registration.System.controller;

import com.example.Course.Registration.System.entity.CourseRegistry;
import com.example.Course.Registration.System.service.CourseRegistryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://127.0.0.1:5500/")
public class CourseRegistryController {

    @Autowired
    CourseRegistryService courseRegistryService;

    @GetMapping("/courseregistry")
    public List<CourseRegistry> availableRegistry(){
        return courseRegistryService.availableRegistry();
    }

    @PostMapping("/courses/save")
    public void saveRegistry( @RequestParam("name") String name, @RequestParam("email") String email,@RequestParam("coursename") String coursename){
        courseRegistryService.saveRegistry(name,email,coursename);
    }
}
