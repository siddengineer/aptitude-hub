package com.aptitudehub.repository;
import com.aptitudehub.model.Problem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProblemRepository extends JpaRepository<Problem, Long> {
    List<Problem> findByTopic(String topic);
    List<Problem> findByDifficulty(Problem.Difficulty difficulty);
    @Query("SELECT DISTINCT p.topic FROM Problem p ORDER BY p.topic")
    List<String> findAllDistinctTopics();
    @Query("SELECT p FROM Problem p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%',:q,'%')) OR LOWER(p.question) LIKE LOWER(CONCAT('%',:q,'%')) OR LOWER(p.tag) LIKE LOWER(CONCAT('%',:q,'%'))")
    List<Problem> searchProblems(String q);
    long countByTopic(String topic);
}
