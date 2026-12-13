package com.skillbridge.repository;
import com.skillbridge.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface CourseRepository extends JpaRepository<Course,Long> {
 List<Course> findByBranch(String branch);
 Optional<Course> findByBranchAndCourseKey(String branch, String courseKey);
}
