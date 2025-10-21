package com.example.Course.Registration.System.service;

import com.example.Course.Registration.System.entity.CourseRegistry;
import com.example.Course.Registration.System.repo.CourseRegistryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CourseRegistryService {

    @Autowired
    CourseRegistryRepo courseRegistryRepo;

    public List<CourseRegistry> availableRegistry() {
       return courseRegistryRepo.findAll();
    }

    public void saveRegistry(String name, String email,String coursename) {
        CourseRegistry courseRegistry = new CourseRegistry(coursename,name,email);
        courseRegistryRepo.save(courseRegistry);
    }
}
