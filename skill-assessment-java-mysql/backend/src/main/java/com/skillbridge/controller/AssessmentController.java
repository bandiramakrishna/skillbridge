package com.skillbridge.controller;

import com.skillbridge.dto.ApiDtos.*;
import com.skillbridge.model.AppUser;
import com.skillbridge.model.AssessmentAttempt;
import com.skillbridge.model.Course;
import com.skillbridge.model.Question;
import com.skillbridge.repository.AttemptRepository;
import com.skillbridge.repository.CourseRepository;
import com.skillbridge.repository.QuestionRepository;
import com.skillbridge.service.CurrentUserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@RestController
@RequestMapping("/api")
public class AssessmentController {
 private final CourseRepository courses;private final QuestionRepository questions;private final AttemptRepository attempts;private final CurrentUserService current;
 public AssessmentController(CourseRepository c,QuestionRepository q,AttemptRepository a,CurrentUserService u){courses=c;questions=q;attempts=a;current=u;}

 @PostMapping("/assessments/{courseId}/submit")
 public AssessmentResponse submit(@PathVariable long courseId,@RequestBody(required = false) SubmitRequest request){
  AppUser user=current.get();
  Course course=courses.findById(courseId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Course not found"));
  if(!course.getBranch().equals(user.getBranch()))throw new ResponseStatusException(HttpStatus.FORBIDDEN,"This course is not available for your branch");
  List<Question> qs=questions.findByCourse(course);int score=0;
  Map<Long,Integer> answers=(request==null||request.answers()==null)?Map.of():request.answers();
  List<AnswerReview> review=new ArrayList<>();Set<String> weak=new LinkedHashSet<>();
  for(Question q:qs){
   Integer selected=answers.get(q.getId());
   boolean correct=selected!=null && selected==q.getCorrectOption();
   if(correct)score++;else weak.add(q.getTopic());
   review.add(new AnswerReview(q.getId(),q.getQuestionText(),q.getTopic(),
    List.of(q.getOptionA(),q.getOptionB(),q.getOptionC(),q.getOptionD()),selected,q.getCorrectOption(),correct,q.getExplanation()));
  }
  AssessmentAttempt a=new AssessmentAttempt();a.setUser(user);a.setCourse(course);a.setScore(score);a.setTotalQuestions(qs.size());a=attempts.save(a);
  List<TopicInsight> topics=weak.stream().map(t->new TopicInsight(t,"Review this topic and practice more questions.")).toList();
  List<String> next=switch(course.getCourseKey()){
   case "java" -> List.of("Data Structures & Algorithms","Spring Boot & REST APIs","Database Management Systems");
   case "python" -> List.of("Data Science & Analytics","Artificial Intelligence & Machine Learning","Django Web Development");
   case "aiml" -> List.of("Python Programming","Data Science & Analytics","Deep Learning Fundamentals");
   case "datascience" -> List.of("Python Programming","SQL for Data Analysis","Artificial Intelligence & Machine Learning");
   case "htmlcss" -> List.of("JavaScript Fundamentals","UI/UX Design Fundamentals","React Frontend Development");
   case "javascript" -> List.of("React Frontend Development","Node.js Backend Development","Java Programming");
   case "dsa" -> List.of("Java Programming","Problem Solving with Python","Competitive Programming");
   default -> List.of("Python Programming","Database Management Systems","Full Stack Development");
  };
  List<Recommendation> recs=next.stream().map(n->new Recommendation(n,"A useful next step to broaden your technical skills.")).toList();
  return new AssessmentResponse(a.getId(),course.getName(),score,qs.size(),qs.isEmpty()?0:(score*100/qs.size()),topics,review,recs);
 }
 @GetMapping("/assessments/history")
 public List<HistoryItem> history(){
  return attempts.findTop10ByUserOrderByAttemptedAtDesc(current.get()).stream().map(a->new HistoryItem(a.getId(),a.getCourse().getName(),a.getScore(),a.getTotalQuestions(),a.getTotalQuestions()==0?0:a.getScore()*100/a.getTotalQuestions(),a.getAttemptedAt().toString())).toList();
 }
}
