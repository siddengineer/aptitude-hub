package com.aptitudehub.dto;

import com.aptitudehub.model.Problem;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;
import java.util.Map;

public class ApiDTOs {

    /* ===== AUTH ===== */

    public static class RegisterRequest {
        @NotBlank @Size(min = 3, max = 30)
        private String username;
        @NotBlank @Email
        private String email;
        @NotBlank @Size(min = 6)
        private String password;

        public RegisterRequest() {}
        public String getUsername()       { return username; }
        public void setUsername(String v) { this.username = v; }
        public String getEmail()          { return email; }
        public void setEmail(String v)    { this.email = v; }
        public String getPassword()       { return password; }
        public void setPassword(String v) { this.password = v; }
    }

    public static class LoginRequest {
        @NotBlank private String username;
        @NotBlank private String password;

        public LoginRequest() {}
        public String getUsername()       { return username; }
        public void setUsername(String v) { this.username = v; }
        public String getPassword()       { return password; }
        public void setPassword(String v) { this.password = v; }
    }

    public static class AuthResponse {
        private String token;
        private String username;
        private String email;
        private Long userId;

        public AuthResponse() {}
        public String getToken()          { return token; }
        public String getUsername()       { return username; }
        public String getEmail()          { return email; }
        public Long getUserId()           { return userId; }

        public static Builder builder()   { return new Builder(); }
        public static class Builder {
            private String token, username, email; private Long userId;
            public Builder token(String v)    { this.token = v;    return this; }
            public Builder username(String v) { this.username = v; return this; }
            public Builder email(String v)    { this.email = v;    return this; }
            public Builder userId(Long v)     { this.userId = v;   return this; }
            public AuthResponse build() {
                AuthResponse r = new AuthResponse();
                r.token = token; r.username = username; r.email = email; r.userId = userId;
                return r;
            }
        }
    }

    /* ===== PROBLEMS ===== */

    public static class ProblemDTO {
        private Long id;
        private String name, question, topic, tag;
        private List<String> options;
        private Problem.Difficulty difficulty;
        private boolean solved;
        private int attempts;

        public ProblemDTO() {}
        public Long getId()                       { return id; }
        public String getName()                   { return name; }
        public String getQuestion()               { return question; }
        public List<String> getOptions()          { return options; }
        public String getTopic()                  { return topic; }
        public String getTag()                    { return tag; }
        public Problem.Difficulty getDifficulty() { return difficulty; }
        public boolean isSolved()                 { return solved; }
        public int getAttempts()                  { return attempts; }

        public static Builder builder() { return new Builder(); }
        public static class Builder {
            private Long id; private String name, question, topic, tag;
            private List<String> options; private Problem.Difficulty difficulty;
            private boolean solved; private int attempts;
            public Builder id(Long v)               { this.id = v;         return this; }
            public Builder name(String v)           { this.name = v;       return this; }
            public Builder question(String v)       { this.question = v;   return this; }
            public Builder options(List<String> v)  { this.options = v;    return this; }
            public Builder topic(String v)          { this.topic = v;      return this; }
            public Builder tag(String v)            { this.tag = v;        return this; }
            public Builder difficulty(Problem.Difficulty v) { this.difficulty = v; return this; }
            public Builder solved(boolean v)        { this.solved = v;     return this; }
            public Builder attempts(int v)          { this.attempts = v;   return this; }
            public ProblemDTO build() {
                ProblemDTO d = new ProblemDTO();
                d.id=id; d.name=name; d.question=question; d.options=options;
                d.topic=topic; d.tag=tag; d.difficulty=difficulty; d.solved=solved; d.attempts=attempts;
                return d;
            }
        }
    }

    public static class ProblemDetailDTO {
        private Long id;
        private String name, question, topic, tag, hint;
        private List<String> options;
        private Problem.Difficulty difficulty;
        private boolean solved;
        private int attempts;

        public ProblemDetailDTO() {}
        public Long getId()                       { return id; }
        public String getName()                   { return name; }
        public String getQuestion()               { return question; }
        public List<String> getOptions()          { return options; }
        public String getTopic()                  { return topic; }
        public String getTag()                    { return tag; }
        public String getHint()                   { return hint; }
        public Problem.Difficulty getDifficulty() { return difficulty; }
        public boolean isSolved()                 { return solved; }
        public int getAttempts()                  { return attempts; }

        public static Builder builder() { return new Builder(); }
        public static class Builder {
            private Long id; private String name, question, topic, tag, hint;
            private List<String> options; private Problem.Difficulty difficulty;
            private boolean solved; private int attempts;
            public Builder id(Long v)               { this.id = v;         return this; }
            public Builder name(String v)           { this.name = v;       return this; }
            public Builder question(String v)       { this.question = v;   return this; }
            public Builder options(List<String> v)  { this.options = v;    return this; }
            public Builder topic(String v)          { this.topic = v;      return this; }
            public Builder tag(String v)            { this.tag = v;        return this; }
            public Builder hint(String v)           { this.hint = v;       return this; }
            public Builder difficulty(Problem.Difficulty v) { this.difficulty = v; return this; }
            public Builder solved(boolean v)        { this.solved = v;     return this; }
            public Builder attempts(int v)          { this.attempts = v;   return this; }
            public ProblemDetailDTO build() {
                ProblemDetailDTO d = new ProblemDetailDTO();
                d.id=id; d.name=name; d.question=question; d.options=options; d.hint=hint;
                d.topic=topic; d.tag=tag; d.difficulty=difficulty; d.solved=solved; d.attempts=attempts;
                return d;
            }
        }
    }

    public static class DailyProblemDTO {
        private Long id;
        private String name, question, topic, tag, date;
        private List<String> options;
        private Problem.Difficulty difficulty;
        private boolean alreadySolved;

        public DailyProblemDTO() {}
        public Long getId()                       { return id; }
        public String getName()                   { return name; }
        public String getQuestion()               { return question; }
        public List<String> getOptions()          { return options; }
        public String getTopic()                  { return topic; }
        public String getTag()                    { return tag; }
        public String getDate()                   { return date; }
        public Problem.Difficulty getDifficulty() { return difficulty; }
        public boolean isAlreadySolved()          { return alreadySolved; }

        public static Builder builder() { return new Builder(); }
        public static class Builder {
            private Long id; private String name, question, topic, tag, date;
            private List<String> options; private Problem.Difficulty difficulty; private boolean alreadySolved;
            public Builder id(Long v)               { this.id = v;           return this; }
            public Builder name(String v)           { this.name = v;         return this; }
            public Builder question(String v)       { this.question = v;     return this; }
            public Builder options(List<String> v)  { this.options = v;      return this; }
            public Builder topic(String v)          { this.topic = v;        return this; }
            public Builder tag(String v)            { this.tag = v;          return this; }
            public Builder date(String v)           { this.date = v;         return this; }
            public Builder difficulty(Problem.Difficulty v) { this.difficulty = v; return this; }
            public Builder alreadySolved(boolean v) { this.alreadySolved = v; return this; }
            public DailyProblemDTO build() {
                DailyProblemDTO d = new DailyProblemDTO();
                d.id=id; d.name=name; d.question=question; d.options=options;
                d.topic=topic; d.tag=tag; d.date=date; d.difficulty=difficulty; d.alreadySolved=alreadySolved;
                return d;
            }
        }
    }

    /* ===== SUBMISSION ===== */

    public static class SubmitAnswerRequest {
        @NotBlank(message = "Selected option is required")
        private String selectedOption;

        public SubmitAnswerRequest() {}
        public String getSelectedOption()       { return selectedOption; }
        public void setSelectedOption(String v) { this.selectedOption = v; }
    }

    public static class SubmitAnswerResponse {
        private boolean correct;
        private String correctAnswer;
        private String hint;
        private long totalSolved;
        private int currentStreak;

        public SubmitAnswerResponse() {}
        public boolean isCorrect()       { return correct; }
        public String getCorrectAnswer() { return correctAnswer; }
        public String getHint()          { return hint; }
        public long getTotalSolved()     { return totalSolved; }
        public int getCurrentStreak()    { return currentStreak; }

        public static Builder builder()  { return new Builder(); }
        public static class Builder {
            private boolean correct; private String correctAnswer, hint;
            private long totalSolved; private int currentStreak;
            public Builder correct(boolean v)      { this.correct = v;       return this; }
            public Builder correctAnswer(String v) { this.correctAnswer = v; return this; }
            public Builder hint(String v)          { this.hint = v;          return this; }
            public Builder totalSolved(long v)     { this.totalSolved = v;   return this; }
            public Builder currentStreak(int v)    { this.currentStreak = v; return this; }
            public SubmitAnswerResponse build() {
                SubmitAnswerResponse r = new SubmitAnswerResponse();
                r.correct=correct; r.correctAnswer=correctAnswer; r.hint=hint;
                r.totalSolved=totalSolved; r.currentStreak=currentStreak;
                return r;
            }
        }
    }

    /* ===== STATS ===== */

    public static class ActivityDTO {
        private String date;
        private int count;

        public ActivityDTO() {}
        public String getDate() { return date; }
        public int getCount()   { return count; }

        public static Builder builder() { return new Builder(); }
        public static class Builder {
            private String date; private int count;
            public Builder date(String v)  { this.date = v;  return this; }
            public Builder count(int v)    { this.count = v; return this; }
            public ActivityDTO build() {
                ActivityDTO d = new ActivityDTO(); d.date = date; d.count = count; return d;
            }
        }
    }

    public static class TopicProgressDTO {
        private String topic;
        private long total, solved, percentage;

        public TopicProgressDTO() {}
        public String getTopic()    { return topic; }
        public long getTotal()      { return total; }
        public long getSolved()     { return solved; }
        public long getPercentage() { return percentage; }

        public static Builder builder() { return new Builder(); }
        public static class Builder {
            private String topic; private long total, solved, percentage;
            public Builder topic(String v)    { this.topic = v;      return this; }
            public Builder total(long v)      { this.total = v;      return this; }
            public Builder solved(long v)     { this.solved = v;     return this; }
            public Builder percentage(long v) { this.percentage = v; return this; }
            public TopicProgressDTO build() {
                TopicProgressDTO d = new TopicProgressDTO();
                d.topic=topic; d.total=total; d.solved=solved; d.percentage=percentage;
                return d;
            }
        }
    }

    public static class UserStatsDTO {
        private long totalSolved, easySolved, mediumSolved, hardSolved, totalProblems;
        private int currentStreak, maxStreak, todaySolved;
        private Map<String, TopicProgressDTO> topicProgress;
        private List<ActivityDTO> activityHeatmap;

        public UserStatsDTO() {}
        public long getTotalSolved()     { return totalSolved; }
        public long getEasySolved()      { return easySolved; }
        public long getMediumSolved()    { return mediumSolved; }
        public long getHardSolved()      { return hardSolved; }
        public long getTotalProblems()   { return totalProblems; }
        public int getCurrentStreak()    { return currentStreak; }
        public int getMaxStreak()        { return maxStreak; }
        public int getTodaySolved()      { return todaySolved; }
        public Map<String, TopicProgressDTO> getTopicProgress()  { return topicProgress; }
        public List<ActivityDTO> getActivityHeatmap()            { return activityHeatmap; }

        public static Builder builder()  { return new Builder(); }
        public static class Builder {
            private long totalSolved, easySolved, mediumSolved, hardSolved, totalProblems;
            private int currentStreak, maxStreak, todaySolved;
            private Map<String, TopicProgressDTO> topicProgress;
            private List<ActivityDTO> activityHeatmap;
            public Builder totalSolved(long v)    { this.totalSolved = v;    return this; }
            public Builder easySolved(long v)     { this.easySolved = v;     return this; }
            public Builder mediumSolved(long v)   { this.mediumSolved = v;   return this; }
            public Builder hardSolved(long v)     { this.hardSolved = v;     return this; }
            public Builder totalProblems(long v)  { this.totalProblems = v;  return this; }
            public Builder currentStreak(int v)   { this.currentStreak = v;  return this; }
            public Builder maxStreak(int v)       { this.maxStreak = v;      return this; }
            public Builder todaySolved(int v)     { this.todaySolved = v;    return this; }
            public Builder topicProgress(Map<String,TopicProgressDTO> v) { this.topicProgress = v; return this; }
            public Builder activityHeatmap(List<ActivityDTO> v)          { this.activityHeatmap = v; return this; }
            public UserStatsDTO build() {
                UserStatsDTO d = new UserStatsDTO();
                d.totalSolved=totalSolved; d.easySolved=easySolved; d.mediumSolved=mediumSolved;
                d.hardSolved=hardSolved; d.totalProblems=totalProblems; d.currentStreak=currentStreak;
                d.maxStreak=maxStreak; d.todaySolved=todaySolved;
                d.topicProgress=topicProgress; d.activityHeatmap=activityHeatmap;
                return d;
            }
        }
    }

    /* ===== CONCEPTS ===== */

    public static class ConceptDTO {
        private String topic, icon, description;
        private List<String> formulas;
        private long totalProblems, solvedProblems;

        public ConceptDTO() {}
        public String getTopic()          { return topic; }
        public String getIcon()           { return icon; }
        public String getDescription()    { return description; }
        public List<String> getFormulas() { return formulas; }
        public long getTotalProblems()    { return totalProblems; }
        public long getSolvedProblems()   { return solvedProblems; }

        public static Builder builder()   { return new Builder(); }
        public static class Builder {
            private String topic, icon, description; private List<String> formulas;
            private long totalProblems, solvedProblems;
            public Builder topic(String v)          { this.topic = v;          return this; }
            public Builder icon(String v)           { this.icon = v;           return this; }
            public Builder description(String v)    { this.description = v;    return this; }
            public Builder formulas(List<String> v) { this.formulas = v;       return this; }
            public Builder totalProblems(long v)    { this.totalProblems = v;  return this; }
            public Builder solvedProblems(long v)   { this.solvedProblems = v; return this; }
            public ConceptDTO build() {
                ConceptDTO d = new ConceptDTO();
                d.topic=topic; d.icon=icon; d.description=description; d.formulas=formulas;
                d.totalProblems=totalProblems; d.solvedProblems=solvedProblems;
                return d;
            }
        }
    }
}
