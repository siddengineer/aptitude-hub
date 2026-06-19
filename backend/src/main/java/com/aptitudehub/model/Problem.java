package com.aptitudehub.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "problems")
public class Problem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String question;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "problem_options", joinColumns = @JoinColumn(name = "problem_id"))
    @Column(name = "option_value")
    @OrderColumn(name = "option_index")
    private List<String> options;

    @Column(nullable = false)
    private String answer;

    @Column(columnDefinition = "TEXT")
    private String hint;

    @Column(nullable = false)
    private String topic;

    @Column(nullable = false)
    private String tag;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Difficulty difficulty;

    public enum Difficulty { Easy, Medium, Hard }

    public Problem() {}

    /* ---------- getters ---------- */
    public Long getId()              { return id; }
    public String getName()          { return name; }
    public String getQuestion()      { return question; }
    public List<String> getOptions() { return options; }
    public String getAnswer()        { return answer; }
    public String getHint()          { return hint; }
    public String getTopic()         { return topic; }
    public String getTag()           { return tag; }
    public Difficulty getDifficulty(){ return difficulty; }

    /* ---------- setters ---------- */
    public void setId(Long v)              { this.id = v; }
    public void setName(String v)          { this.name = v; }
    public void setQuestion(String v)      { this.question = v; }
    public void setOptions(List<String> v) { this.options = v; }
    public void setAnswer(String v)        { this.answer = v; }
    public void setHint(String v)          { this.hint = v; }
    public void setTopic(String v)         { this.topic = v; }
    public void setTag(String v)           { this.tag = v; }
    public void setDifficulty(Difficulty v){ this.difficulty = v; }

    /* ---------- builder ---------- */
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String name, question, answer, hint, topic, tag;
        private List<String> options;
        private Difficulty difficulty;

        public Builder name(String v)          { this.name = v;       return this; }
        public Builder question(String v)      { this.question = v;   return this; }
        public Builder options(List<String> v) { this.options = v;    return this; }
        public Builder answer(String v)        { this.answer = v;     return this; }
        public Builder hint(String v)          { this.hint = v;       return this; }
        public Builder topic(String v)         { this.topic = v;      return this; }
        public Builder tag(String v)           { this.tag = v;        return this; }
        public Builder difficulty(Difficulty v){ this.difficulty = v; return this; }

        public Problem build() {
            Problem p = new Problem();
            p.name = name; p.question = question; p.options = options;
            p.answer = answer; p.hint = hint; p.topic = topic;
            p.tag = tag; p.difficulty = difficulty;
            return p;
        }
    }
}
