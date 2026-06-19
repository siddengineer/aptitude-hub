package com.aptitudehub.controller;
import com.aptitudehub.dto.ApiDTOs.*;
import com.aptitudehub.model.User;
import com.aptitudehub.service.ProgressService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/progress")
public class ProgressController {
    @Autowired private ProgressService progressService;

    @PostMapping("/{problemId}/submit")
    public ResponseEntity<?> submit(@PathVariable Long problemId,
                                    @Valid @RequestBody SubmitAnswerRequest req,
                                    @AuthenticationPrincipal User user) {
        try { return ResponseEntity.ok(progressService.submitAnswer(problemId, req.getSelectedOption(), user)); }
        catch (IllegalArgumentException e) { return ResponseEntity.badRequest().body(Map.of("error", e.getMessage())); }
    }

    @GetMapping("/stats")
    public ResponseEntity<UserStatsDTO> stats(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(progressService.getUserStats(user));
    }

    @GetMapping("/streak")
    public ResponseEntity<?> streak(@AuthenticationPrincipal User user) {
        UserStatsDTO s = progressService.getUserStats(user);
        return ResponseEntity.ok(Map.of("currentStreak", s.getCurrentStreak(),
                "maxStreak", s.getMaxStreak(), "todaySolved", s.getTodaySolved()));
    }
}
