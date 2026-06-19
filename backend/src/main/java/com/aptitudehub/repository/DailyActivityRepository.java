package com.aptitudehub.repository;
import com.aptitudehub.model.DailyActivity;
import com.aptitudehub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface DailyActivityRepository extends JpaRepository<DailyActivity, Long> {
    Optional<DailyActivity> findByUserAndActivityDate(User user, LocalDate date);
    List<DailyActivity> findByUserAndActivityDateBetweenOrderByActivityDateAsc(User user, LocalDate from, LocalDate to);
    @Query("SELECT da FROM DailyActivity da WHERE da.user=:user ORDER BY da.activityDate DESC")
    List<DailyActivity> findByUserOrderByDateDesc(@Param("user") User user);
}
