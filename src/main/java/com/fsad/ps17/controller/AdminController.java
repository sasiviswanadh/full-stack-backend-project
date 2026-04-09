package com.fsad.ps17.controller;

import com.fsad.ps17.entity.Content;
import com.fsad.ps17.entity.Discussion;
import com.fsad.ps17.entity.Guidance;
import com.fsad.ps17.entity.Initiative;
import com.fsad.ps17.entity.ResourceItem;
import com.fsad.ps17.repository.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasAuthority('ROLE_ADMIN')")
public class AdminController {
    private final ContentRepository contentRepository;
    private final ResourceItemRepository resourceItemRepository;
    private final DiscussionRepository discussionRepository;
    private final InitiativeRepository initiativeRepository;
    private final GuidanceRepository guidanceRepository;

    public AdminController(ContentRepository contentRepository,
                           ResourceItemRepository resourceItemRepository,
                           DiscussionRepository discussionRepository,
                           InitiativeRepository initiativeRepository,
                           GuidanceRepository guidanceRepository) {
        this.contentRepository = contentRepository;
        this.resourceItemRepository = resourceItemRepository;
        this.discussionRepository = discussionRepository;
        this.initiativeRepository = initiativeRepository;
        this.guidanceRepository = guidanceRepository;
    }

    @PostMapping("/content")
    public Content createContent(@RequestBody Content content) {
        return contentRepository.save(content);
    }

    @PostMapping("/resource")
    public ResourceItem createResource(@RequestBody ResourceItem resource) {
        return resourceItemRepository.save(resource);
    }

    @PostMapping("/discussion")
    public Discussion createDiscussion(@RequestBody Discussion discussion) {
        return discussionRepository.save(discussion);
    }

    @PostMapping("/initiative")
    public Initiative createInitiative(@RequestBody Initiative initiative) {
        return initiativeRepository.save(initiative);
    }

    @PostMapping("/guidance")
    public Guidance createGuidance(@RequestBody Guidance guidance) {
        return guidanceRepository.save(guidance);
    }

    @GetMapping("/all")
    public List<Content> getAllContents() {
        return contentRepository.findAll();
    }
}
