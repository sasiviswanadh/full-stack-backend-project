package com.fsad.ps17.controller;

import com.fsad.ps17.entity.Discussion;
import com.fsad.ps17.entity.Initiative;
import com.fsad.ps17.repository.DiscussionRepository;
import com.fsad.ps17.repository.InitiativeRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/farmer")
@PreAuthorize("hasAuthority('ROLE_FARMER')")
public class FarmerController {
    private final DiscussionRepository discussionRepository;
    private final InitiativeRepository initiativeRepository;

    public FarmerController(DiscussionRepository discussionRepository, InitiativeRepository initiativeRepository) {
        this.discussionRepository = discussionRepository;
        this.initiativeRepository = initiativeRepository;
    }

    @PostMapping("/discussion")
    public Discussion postDiscussion(@RequestBody Discussion discussion) {
        return discussionRepository.save(discussion);
    }

    @GetMapping("/initiatives")
    public List<Initiative> getAvailableInitiatives() {
        return initiativeRepository.findAll();
    }
}
