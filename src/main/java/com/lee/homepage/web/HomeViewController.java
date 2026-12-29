package com.lee.homepage.web;

import com.lee.homepage.profile.ProfileService;
import com.lee.homepage.project.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeViewController {

    private final ProfileService profileService;
    private final ProjectService projectService;

    public HomeViewController(ProfileService profileService, ProjectService projectService) {
        this.profileService = profileService;
        this.projectService = projectService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("profile", profileService.getProfile());
        model.addAttribute("projects", projectService.getProjects());
        return "home";
    }

    @GetMapping("/study-garden")
    public String studyGarden(Model model) {
        return "study-garden";
    }
}
