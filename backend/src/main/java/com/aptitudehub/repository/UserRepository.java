package com.aptitudehub.repository;
import com.aptitudehub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUname(String uname);
    boolean existsByUname(String uname);
    boolean existsByEmail(String email);
}
