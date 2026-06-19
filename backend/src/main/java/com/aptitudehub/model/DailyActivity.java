package com.aptitudehub.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "daily_activity",
       uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "activity_date"}))
public class DailyActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "activity_date", nullable = false)
    private LocalDate activityDate;

    @Column(name = "problems_solved")
    private int problemsSolved = 0;

    public DailyActivity() {}

    /* ---------- getters ---------- */
    public Long getId()                { return id; }
    public User getUser()              { return user; }
    public LocalDate getActivityDate() { return activityDate; }
    public int getProblemsSolved()     { return problemsSolved; }

    /* ---------- setters ---------- */
    public void setId(Long v)                     { this.id = v; }
    public void setUser(User v)                   { this.user = v; }
    public void setActivityDate(LocalDate v)      { this.activityDate = v; }
    public void setProblemsSolved(int v)          { this.problemsSolved = v; }

    /* ---------- builder ---------- */
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private User user;
        private LocalDate activityDate;
        private int problemsSolved = 0;

        public Builder user(User v)              { this.user = v;           return this; }
        public Builder activityDate(LocalDate v) { this.activityDate = v;   return this; }
        public Builder problemsSolved(int v)     { this.problemsSolved = v; return this; }

        public DailyActivity build() {
            DailyActivity da = new DailyActivity();
            da.user = user; da.activityDate = activityDate; da.problemsSolved = problemsSolved;
            return da;
        }
    }
}
