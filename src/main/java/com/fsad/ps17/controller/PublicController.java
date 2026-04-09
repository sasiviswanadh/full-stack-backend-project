package com.fsad.ps17.controller;

import com.fsad.ps17.entity.*;
import com.fsad.ps17.repository.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/public")
public class PublicController {
    private final ContentRepository contentRepository;
    private final ResourceItemRepository resourceItemRepository;
    private final DiscussionRepository discussionRepository;
    private final InitiativeRepository initiativeRepository;
    private final GuidanceRepository guidanceRepository;

    public PublicController(ContentRepository contentRepository,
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

    @GetMapping("/contents")
    public List<Content> getContents() {
        return contentRepository.findAll();
    }

    @GetMapping("/resources")
    public List<ResourceItem> getResources() {
        return resourceItemRepository.findAll();
    }

    @GetMapping("/discussions")
    public List<Discussion> getDiscussions() {
        return discussionRepository.findAll();
    }

    @GetMapping("/initiatives")
    public List<Initiative> getInitiatives() {
        return initiativeRepository.findAll();
    }

    @GetMapping("/guidance")
    public List<Guidance> getGuidance() {
        return guidanceRepository.findAll();
    }
}
