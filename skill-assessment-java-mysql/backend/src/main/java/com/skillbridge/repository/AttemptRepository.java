package com.skillbridge.repository;
import com.skillbridge.model.AssessmentAttempt;
import com.skillbridge.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AttemptRepository extends JpaRepository<AssessmentAttempt,Long> {
 List<AssessmentAttempt> findTop10ByUserOrderByAttemptedAtDesc(AppUser user);
 List<AssessmentAttempt> findByUser(AppUser user);
}
