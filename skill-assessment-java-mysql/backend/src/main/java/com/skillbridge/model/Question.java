package com.skillbridge.model;

import jakarta.persistence.*;

@Entity
@Table(name = "questions")
public class Question {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional=false) @JoinColumn(name="course_id")
    private Course course;
    @Column(nullable=false, length=1000) private String questionText;
    @Column(nullable=false) private String topic;
    @Column(nullable=false) private String optionA;
    @Column(nullable=false) private String optionB;
    @Column(nullable=false) private String optionC;
    @Column(nullable=false) private String optionD;
    @Column(nullable=false) private int correctOption;
    @Column(length=1000) private String explanation;

    public Long getId(){return id;}
    public Course getCourse(){return course;} public void setCourse(Course v){course=v;}
    public String getQuestionText(){return questionText;} public void setQuestionText(String v){questionText=v;}
    public String getTopic(){return topic;} public void setTopic(String v){topic=v;}
    public String getOptionA(){return optionA;} public void setOptionA(String v){optionA=v;}
    public String getOptionB(){return optionB;} public void setOptionB(String v){optionB=v;}
    public String getOptionC(){return optionC;} public void setOptionC(String v){optionC=v;}
    public String getOptionD(){return optionD;} public void setOptionD(String v){optionD=v;}
    public int getCorrectOption(){return correctOption;} public void setCorrectOption(int v){correctOption=v;}
    public String getExplanation(){return explanation;} public void setExplanation(String v){explanation=v;}
}
