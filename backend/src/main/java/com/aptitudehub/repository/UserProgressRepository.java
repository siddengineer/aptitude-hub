package com.aptitudehub.repository;
import com.aptitudehub.model.Problem;
import com.aptitudehub.model.User;
import com.aptitudehub.model.UserProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserProgressRepository extends JpaRepository<UserProgress, Long> {
    Optional<UserProgress> findByUserAndProblem(User user, Problem problem);
    @Query("SELECT COUNT(up) FROM UserProgress up WHERE up.user=:user AND up.correct=true")
    long countSolvedByUser(@Param("user") User user);
    @Query("SELECT COUNT(up) FROM UserProgress up WHERE up.user=:user AND up.correct=true AND up.problem.difficulty=:diff")
    long countSolvedByUserAndDifficulty(@Param("user") User user, @Param("diff") Problem.Difficulty diff);
    @Query("SELECT COUNT(up) FROM UserProgress up WHERE up.user=:user AND up.correct=true AND up.problem.topic=:topic")
    long countSolvedByUserAndTopic(@Param("user") User user, @Param("topic") String topic);
    boolean existsByUserAndProblemAndCorrect(User user, Problem problem, boolean correct);
}
