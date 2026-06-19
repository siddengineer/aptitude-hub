package com.aptitudehub.controller;
import com.aptitudehub.dto.ApiDTOs.*;
import com.aptitudehub.model.User;
import com.aptitudehub.service.ProblemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/problems")
public class ProblemController {
    @Autowired private ProblemService problemService;

    @GetMapping
    public ResponseEntity<List<ProblemDTO>> getAll(
            @RequestParam(required=false) String topic,
            @RequestParam(required=false) String difficulty,
            @RequestParam(required=false) String q,
            @AuthenticationPrincipal User user) {
        List<ProblemDTO> list;
        if (q != null && !q.isBlank()) list = problemService.searchProblems(q, user);
        else if (topic != null && difficulty != null)
            list = problemService.getProblemsByTopic(topic, user).stream()
                    .filter(p -> p.getDifficulty().name().equalsIgnoreCase(difficulty)).toList();
        else if (topic != null) list = problemService.getProblemsByTopic(topic, user);
        else if (difficulty != null) list = problemService.getProblemsByDifficulty(difficulty, user);
        else list = problemService.getAllProblems(user);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id, @AuthenticationPrincipal User user) {
        try { return ResponseEntity.ok(problemService.getProblemDetail(id, user)); }
        catch (IllegalArgumentException e) { return ResponseEntity.notFound().build(); }
    }

    @GetMapping("/daily")
    public ResponseEntity<DailyProblemDTO> getDaily(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(problemService.getDailyProblem(user));
    }

    @GetMapping("/topics")
    public ResponseEntity<List<String>> getTopics() {
        return ResponseEntity.ok(problemService.getAllTopics());
    }
}
