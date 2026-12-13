package com.skillbridge.model;

import jakarta.persistence.*;

@Entity
@Table(name = "courses", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"branch", "course_key"})
})
public class Course {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false) private String branch;
    @Column(nullable=false) private String name;
    @Column(name = "course_key", nullable=false) private String courseKey;
    @Column(length=1000) private String description;
    private String level;
    private String symbol;

    public Long getId(){return id;}
    public String getBranch(){return branch;} public void setBranch(String v){branch=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getCourseKey(){return courseKey;} public void setCourseKey(String v){courseKey=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getLevel(){return level;} public void setLevel(String v){level=v;}
    public String getSymbol(){return symbol;} public void setSymbol(String v){symbol=v;}
}
