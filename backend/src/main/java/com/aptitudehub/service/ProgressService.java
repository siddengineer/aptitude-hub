package com.aptitudehub.service;

import com.aptitudehub.dto.ApiDTOs.*;
import com.aptitudehub.model.*;
import com.aptitudehub.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProgressService {

    @Autowired private ProblemRepository problemRepository;
    @Autowired private UserProgressRepository progressRepository;
    @Autowired private DailyActivityRepository activityRepository;

    @Transactional
    public SubmitAnswerResponse submitAnswer(Long problemId, String selectedOption, User user) {
        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new IllegalArgumentException("Problem not found: " + problemId));

        boolean correct = isCorrect(selectedOption, problem.getAnswer());

        Optional<UserProgress> existing = progressRepository.findByUserAndProblem(user, problem);
        UserProgress progress;
        if (existing.isPresent()) {
            progress = existing.get();
            progress.setAttempts(progress.getAttempts() + 1);
            if (correct && !progress.isCorrect()) progress.setCorrect(true);
        } else {
            progress = UserProgress.builder()
                    .user(user).problem(problem).correct(correct).attempts(1)
                    .solvedDate(LocalDate.now()).build();
        }
        progressRepository.save(progress);

        if (correct) updateDailyActivity(user);

        long totalSolved = progressRepository.countSolvedByUser(user);
        int streak = calculateStreak(user);

        return SubmitAnswerResponse.builder()
                .correct(correct)
                .correctAnswer(correct ? null : problem.getAnswer())
                .hint(correct ? null : problem.getHint())
                .totalSolved(totalSolved)
                .currentStreak(streak)
                .build();
    }

    public UserStatsDTO getUserStats(User user) {
        long totalSolved  = progressRepository.countSolvedByUser(user);
        long easySolved   = progressRepository.countSolvedByUserAndDifficulty(user, Problem.Difficulty.Easy);
        long mediumSolved = progressRepository.countSolvedByUserAndDifficulty(user, Problem.Difficulty.Medium);
        long hardSolved   = progressRepository.countSolvedByUserAndDifficulty(user, Problem.Difficulty.Hard);
        long totalProblems = problemRepository.count();
        int streak    = calculateStreak(user);
        int maxStreak = calculateMaxStreak(user);
        int todaySolved = getTodaySolved(user);

        List<String> topics = problemRepository.findAllDistinctTopics();
        Map<String, TopicProgressDTO> topicProgress = new LinkedHashMap<>();
        for (String topic : topics) {
            long total  = problemRepository.countByTopic(topic);
            long solved = progressRepository.countSolvedByUserAndTopic(user, topic);
            long pct    = total > 0 ? Math.round(solved * 100.0 / total) : 0;
            topicProgress.put(topic, TopicProgressDTO.builder()
                    .topic(topic).total(total).solved(solved).percentage(pct).build());
        }

        LocalDate today = LocalDate.now();
        LocalDate from  = today.minusDays(90);
        List<DailyActivity> acts = activityRepository
                .findByUserAndActivityDateBetweenOrderByActivityDateAsc(user, from, today);
        Map<LocalDate, Integer> actMap = acts.stream()
                .collect(Collectors.toMap(DailyActivity::getActivityDate, DailyActivity::getProblemsSolved));

        List<ActivityDTO> heatmap = new ArrayList<>();
        for (int i = 90; i >= 0; i--) {
            LocalDate d = today.minusDays(i);
            heatmap.add(ActivityDTO.builder().date(d.toString()).count(actMap.getOrDefault(d, 0)).build());
        }

        return UserStatsDTO.builder()
                .totalSolved(totalSolved).easySolved(easySolved).mediumSolved(mediumSolved)
                .hardSolved(hardSolved).totalProblems(totalProblems)
                .currentStreak(streak).maxStreak(maxStreak).todaySolved(todaySolved)
                .topicProgress(topicProgress).activityHeatmap(heatmap)
                .build();
    }

    /* ---------- helpers ---------- */

    private boolean isCorrect(String selected, String answer) {
        if (selected == null || answer == null) return false;
        String s = selected.trim().toLowerCase();
        String a = answer.trim().toLowerCase();
        return a.equals(s) || a.contains(s) || s.contains(a.split("\\s+")[0]);
    }

    private void updateDailyActivity(User user) {
        LocalDate today = LocalDate.now();
        Optional<DailyActivity> existing = activityRepository.findByUserAndActivityDate(user, today);
        DailyActivity da;
        if (existing.isPresent()) {
            da = existing.get();
            da.setProblemsSolved(da.getProblemsSolved() + 1);
        } else {
            da = DailyActivity.builder().user(user).activityDate(today).problemsSolved(1).build();
        }
        activityRepository.save(da);
    }

    private int calculateStreak(User user) {
        List<DailyActivity> acts = activityRepository.findByUserOrderByDateDesc(user);
        if (acts.isEmpty()) return 0;
        LocalDate expected = LocalDate.now();
        int streak = 0;
        for (DailyActivity da : acts) {
            if (da.getProblemsSolved() == 0) continue;
            if (da.getActivityDate().equals(expected) || da.getActivityDate().equals(expected.minusDays(1))) {
                streak++;
                expected = da.getActivityDate().minusDays(1);
            } else break;
        }
        return streak;
    }

    private int calculateMaxStreak(User user) {
        List<DailyActivity> acts = activityRepository.findByUserOrderByDateDesc(user);
        if (acts.isEmpty()) return 0;
        acts.sort(Comparator.comparing(DailyActivity::getActivityDate));
        int max = 0, cur = 0;
        LocalDate prev = null;
        for (DailyActivity da : acts) {
            if (da.getProblemsSolved() == 0) { cur = 0; prev = null; continue; }
            if (prev == null || da.getActivityDate().equals(prev.plusDays(1))) { cur++; }
            else { cur = 1; }
            max = Math.max(max, cur);
            prev = da.getActivityDate();
        }
        return max;
    }

    private int getTodaySolved(User user) {
        return activityRepository.findByUserAndActivityDate(user, LocalDate.now())
                .map(DailyActivity::getProblemsSolved).orElse(0);
    }
}
