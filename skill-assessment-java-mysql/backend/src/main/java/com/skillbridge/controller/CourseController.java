package com.skillbridge.controller;

import com.skillbridge.dto.ApiDtos.CourseResponse;
import com.skillbridge.dto.ApiDtos.QuestionResponse;
import com.skillbridge.model.Course;
import com.skillbridge.repository.CourseRepository;
import com.skillbridge.repository.QuestionRepository;
import com.skillbridge.service.CurrentUserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CourseController {

    private final CourseRepository courses;
    private final QuestionRepository questions;
    private final CurrentUserService current;

    public CourseController(CourseRepository courses,
                            QuestionRepository questions,
                            CurrentUserService current) {
        this.courses = courses;
        this.questions = questions;
        this.current = current;
    }

    @GetMapping("/courses")
    public List<CourseResponse> getCourses() {
        return courses.findByBranch(current.get().getBranch())
                .stream()
                .map(course -> new CourseResponse(
                        course.getId(),
                        course.getCourseKey(),
                        course.getName(),
                        course.getBranch(),
                        course.getDescription(),
                        course.getLevel(),
                        course.getSymbol(),
                        questions.findByCourse(course).size()
                ))
                .toList();
    }

    @GetMapping("/courses/{id}/questions")
    public List<QuestionResponse> getQuestions(@PathVariable long id) {
        Course course = courses.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));

        if (!course.getBranch().equals(current.get().getBranch())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Course does not belong to your branch");
        }

        return questions.findByCourse(course)
                .stream()
                .map(question -> new QuestionResponse(
                        question.getId(),
                        question.getQuestionText(),
                        question.getTopic(),
                        List.of(question.getOptionA(), question.getOptionB(),
                                question.getOptionC(), question.getOptionD())
                ))
                .toList();
    }
}
