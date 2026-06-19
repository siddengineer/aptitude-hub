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
@RequestMapping("/api/concepts")
public class ConceptsController {
    @Autowired private ProblemService problemService;

    @GetMapping
    public ResponseEntity<List<ConceptDTO>> getConcepts(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(problemService.getConcepts(user));
    }
}
