package com.skillbridge.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillbridge.model.Course;
import com.skillbridge.model.Question;
public interface QuestionRepository extends JpaRepository<Question,Long> {
 List<Question> findByCourse(Course course);
 boolean existsByCourseAndQuestionText(
    Course course,
    String questionText
);
}
