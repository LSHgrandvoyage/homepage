package com.lee.homepage;

import com.lee.homepage.dto.Profile;
import com.lee.homepage.dto.Project;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HomepageController {

    private final HomepageService homepageService;

    public HomepageController(HomepageService homepageService) {
        this.homepageService = homepageService;
    }

    @GetMapping("/api/profile")
    public Profile getProfile() {
        return homepageService.getProfile();
    }

    @GetMapping("/api/projects")
    public List<Project> getProjects(){
        return homepageService.getProjects();
    }

    @GetMapping("/api/projects/{id}")
    public Project getProjectById(@PathVariable Long id) {
        return homepageService.getProject(id);
    }
}
