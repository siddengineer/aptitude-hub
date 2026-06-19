package com.aptitudehub.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_progress",
       uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "problem_id"}))
public class UserProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "problem_id", nullable = false)
    private Problem problem;

    @Column(nullable = false)
    private boolean correct;

    @Column(name = "attempts")
    private int attempts = 0;

    @Column(name = "solved_at")
    private LocalDateTime solvedAt;

    @Column(name = "solved_date")
    private LocalDate solvedDate;

    public UserProgress() {}

    @PrePersist
    @PreUpdate
    public void preUpdate() {
        this.solvedAt = LocalDateTime.now();
        if (this.solvedDate == null) this.solvedDate = LocalDate.now();
    }

    /* ---------- getters ---------- */
    public Long getId()              { return id; }
    public User getUser()            { return user; }
    public Problem getProblem()      { return problem; }
    public boolean isCorrect()       { return correct; }
    public int getAttempts()         { return attempts; }
    public LocalDateTime getSolvedAt()  { return solvedAt; }
    public LocalDate getSolvedDate()    { return solvedDate; }

    /* ---------- setters ---------- */
    public void setId(Long v)              { this.id = v; }
    public void setUser(User v)            { this.user = v; }
    public void setProblem(Problem v)      { this.problem = v; }
    public void setCorrect(boolean v)      { this.correct = v; }
    public void setAttempts(int v)         { this.attempts = v; }
    public void setSolvedAt(LocalDateTime v) { this.solvedAt = v; }
    public void setSolvedDate(LocalDate v)   { this.solvedDate = v; }

    /* ---------- builder ---------- */
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private User user;
        private Problem problem;
        private boolean correct;
        private int attempts = 0;
        private LocalDate solvedDate;

        public Builder user(User v)          { this.user = v;        return this; }
        public Builder problem(Problem v)    { this.problem = v;     return this; }
        public Builder correct(boolean v)    { this.correct = v;     return this; }
        public Builder attempts(int v)       { this.attempts = v;    return this; }
        public Builder solvedDate(LocalDate v){ this.solvedDate = v; return this; }

        public UserProgress build() {
            UserProgress up = new UserProgress();
            up.user = user; up.problem = problem; up.correct = correct;
            up.attempts = attempts; up.solvedDate = solvedDate;
            return up;
        }
    }
}
