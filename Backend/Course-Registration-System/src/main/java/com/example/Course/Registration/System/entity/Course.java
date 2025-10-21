package com.example.Course.Registration.System.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Course {
    @Id
    private String courseId;
    private String courseName;
    private String trainer;
    private int duration_in_weeks;

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getTrainer() {
        return trainer;
    }

    public void setTrainer(String trainer) {
        this.trainer = trainer;
    }

    public int getDuration_in_weeks() {
        return duration_in_weeks;
    }

    public void setDuration_in_weeks(int duration_in_weeks) {
        this.duration_in_weeks = duration_in_weeks;
    }
}
