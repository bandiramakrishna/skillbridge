package com.skillbridge.repository;
import com.skillbridge.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface UserRepository extends JpaRepository<AppUser,Long> {
 Optional<AppUser> findByEmail(String email);
 Optional<AppUser> findByAuthToken(String authToken);
}
