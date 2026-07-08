package org.example.session7.controller;

import org.example.session7.dto.CandidateCreateDTO;
import org.example.session7.entity.Candidate;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/candidates")
public class CandidateController {

    private final List<Candidate> candidates = new ArrayList<>();
    private int currentId = 1;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Candidate createCandidate(
            @Valid @RequestBody CandidateCreateDTO dto) {

        Candidate candidate = new Candidate(
                currentId++,
                dto.getFullName(),
                dto.getEmail(),
                dto.getAge(),
                dto.getYearsOfExperience()
        );

        candidates.add(candidate);

        return candidate;
    }
}