package com.skillbridge.model;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name="assessment_attempts")
public class AssessmentAttempt {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional=false) private AppUser user;
    @ManyToOne(optional=false) private Course course;
    private int score;
    private int totalQuestions;
    private LocalDateTime attemptedAt;

    @PrePersist void onCreate(){attemptedAt=LocalDateTime.now();}
    public Long getId(){return id;}
    public AppUser getUser(){return user;} public void setUser(AppUser v){user=v;}
    public Course getCourse(){return course;} public void setCourse(Course v){course=v;}
    public int getScore(){return score;} public void setScore(int v){score=v;}
    public int getTotalQuestions(){return totalQuestions;} public void setTotalQuestions(int v){totalQuestions=v;}
    public LocalDateTime getAttemptedAt(){return attemptedAt;}
}
