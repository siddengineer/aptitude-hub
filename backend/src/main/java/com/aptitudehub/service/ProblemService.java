package com.aptitudehub.service;

import com.aptitudehub.dto.ApiDTOs.*;
import com.aptitudehub.model.Problem;
import com.aptitudehub.model.User;
import com.aptitudehub.repository.ProblemRepository;
import com.aptitudehub.repository.UserProgressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProblemService {

    @Autowired private ProblemRepository problemRepository;
    @Autowired private UserProgressRepository progressRepository;

    public List<ProblemDTO> getAllProblems(User user) {
        return problemRepository.findAll().stream()
                .map(p -> toDTO(p, user)).collect(Collectors.toList());
    }

    public List<ProblemDTO> getProblemsByTopic(String topic, User user) {
        return problemRepository.findByTopic(topic).stream()
                .map(p -> toDTO(p, user)).collect(Collectors.toList());
    }

    public List<ProblemDTO> getProblemsByDifficulty(String diff, User user) {
        return problemRepository.findByDifficulty(Problem.Difficulty.valueOf(diff)).stream()
                .map(p -> toDTO(p, user)).collect(Collectors.toList());
    }

    public List<ProblemDTO> searchProblems(String q, User user) {
        return problemRepository.searchProblems(q).stream()
                .map(p -> toDTO(p, user)).collect(Collectors.toList());
    }

    public ProblemDetailDTO getProblemDetail(Long id, User user) {
        Problem p = problemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Problem not found: " + id));
        boolean solved   = user != null && progressRepository.existsByUserAndProblemAndCorrect(user, p, true);
        int attempts     = user != null ? progressRepository.findByUserAndProblem(user, p)
                .map(up -> up.getAttempts()).orElse(0) : 0;
        return ProblemDetailDTO.builder()
                .id(p.getId()).name(p.getName()).question(p.getQuestion()).options(p.getOptions())
                .topic(p.getTopic()).tag(p.getTag()).difficulty(p.getDifficulty())
                .hint(p.getHint()).solved(solved).attempts(attempts).build();
    }

    public DailyProblemDTO getDailyProblem(User user) {
        List<Problem> all = problemRepository.findAll();
        int idx = (int) (LocalDate.now().getDayOfYear() % all.size());
        Problem p = all.get(idx);
        boolean solved = user != null && progressRepository.existsByUserAndProblemAndCorrect(user, p, true);
        return DailyProblemDTO.builder()
                .id(p.getId()).name(p.getName()).question(p.getQuestion()).options(p.getOptions())
                .topic(p.getTopic()).tag(p.getTag()).difficulty(p.getDifficulty())
                .date(LocalDate.now().toString()).alreadySolved(solved).build();
    }

    public List<String> getAllTopics() {
        return problemRepository.findAllDistinctTopics();
    }

    public List<ConceptDTO> getConcepts(User user) {
        return problemRepository.findAllDistinctTopics().stream().map(topic -> {
            long total  = problemRepository.countByTopic(topic);
            long solved = user != null ? progressRepository.countSolvedByUserAndTopic(user, topic) : 0;
            return ConceptDTO.builder()
                    .topic(topic).icon(icon(topic)).description(desc(topic))
                    .formulas(formulas(topic)).totalProblems(total).solvedProblems(solved).build();
        }).collect(Collectors.toList());
    }

    /* ---------- helpers ---------- */

    private ProblemDTO toDTO(Problem p, User user) {
        boolean solved   = user != null && progressRepository.existsByUserAndProblemAndCorrect(user, p, true);
        int attempts     = user != null ? progressRepository.findByUserAndProblem(user, p)
                .map(up -> up.getAttempts()).orElse(0) : 0;
        return ProblemDTO.builder()
                .id(p.getId()).name(p.getName()).question(p.getQuestion()).options(p.getOptions())
                .topic(p.getTopic()).tag(p.getTag()).difficulty(p.getDifficulty())
                .solved(solved).attempts(attempts).build();
    }

    private String icon(String t) {
        return switch (t) {
            case "Area" -> "📐"; case "Averages" -> "📊"; case "Calendar" -> "📅";
            case "Profit & Loss" -> "💰"; case "Time & Work" -> "⚙️"; case "Clocks" -> "🕐";
            default -> "📚";
        };
    }

    private String desc(String t) {
        return switch (t) {
            case "Area" -> "Rectangles, squares, triangles, circles, and composite shapes.";
            case "Averages" -> "Mean, weighted average, speed averages and correction problems.";
            case "Calendar" -> "Odd days, leap years, day-of-week calculations.";
            case "Profit & Loss" -> "Cost price, selling price, discounts, and successive profits.";
            case "Time & Work" -> "Work rates, combined work, pipes and cisterns.";
            case "Clocks" -> "Angle between hands, coincidences, and gaining/losing clocks.";
            default -> "Practice problems for " + t;
        };
    }

    private List<String> formulas(String t) {
        return switch (t) {
            case "Area" -> List.of("Rectangle Area = l × b","Square Area = a²",
                "Triangle Area = ½ × b × h","Heron: √(s(s-a)(s-b)(s-c))","Circle Area = πr²",
                "Circumference = 2πr","Rhombus Area = ½×d₁×d₂","Trapezium = ½(a+b)h","Sector = (θ/360)πr²");
            case "Averages" -> List.of("Average = Sum/Count","Weighted Avg = Σwx/Σw",
                "Harmonic Mean = 3abc/(ab+bc+ca)");
            case "Calendar" -> List.of("Ordinary year = 1 odd day","Leap year = 2 odd days",
                "Century (÷400) = 0 odd days","Century (not ÷400) = 5 odd days",
                "0=Sun 1=Mon 2=Tue 3=Wed 4=Thu 5=Fri 6=Sat");
            case "Profit & Loss" -> List.of("Gain% = (Gain/CP)×100","SP = CP×(100+G%)/100",
                "CP = SP×100/(100+G%)","Net% on equal SP = -(x²/100)%");
            case "Time & Work" -> List.of("1-day work = 1/n","Together = ab/(a+b)",
                "Men×Days = constant","Efficiency ∝ 1/Time");
            case "Clocks" -> List.of("Hour hand = 0.5°/min","Minute hand = 6°/min",
                "Relative = 5.5°/min","Angle = |30H - 5.5M|","Coincide every 65 5/11 min",
                "Right angles: 44/day","Straight opposite: 22/day");
            default -> List.of();
        };
    }
}
