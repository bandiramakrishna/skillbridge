package com.skillbridge.dto;
import java.util.List;
import java.util.Map;
public class ApiDtos {
 public record CourseResponse(Long id,String courseKey,String name,String branch,String description,String level,String symbol,int questionCount) {}
 public record QuestionResponse(Long id,String questionText,String topic,List<String> options) {}
 public record SubmitRequest(Map<Long,Integer> answers) {}
 public record AnswerReview(Long questionId,String questionText,String topic,List<String> options,
     Integer selectedOption,int correctOption,boolean correct,String explanation) {}
 public record TopicInsight(String topic,String message) {}
 public record Recommendation(String courseName,String reason) {}
 public record AssessmentResponse(Long attemptId,String courseName,int score,int total,int percentage,
     List<TopicInsight> weakTopics,List<AnswerReview> answers,List<Recommendation> recommendations) {}
 public record HistoryItem(Long id,String courseName,int score,int total,int percentage,String attemptedAt) {}
}
