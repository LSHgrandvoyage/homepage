package com.lee.homepage.web;

import com.lee.homepage.profile.Profile;
import com.lee.homepage.profile.ProfileService;
import com.lee.homepage.project.Project;
import com.lee.homepage.project.ProjectService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HomeViewController.class)
public class HomeViewControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProfileService profileService;
    @MockitoBean
    private ProjectService projectService;

    @Test
    @DisplayName("/ 은 profile과 projects를 담은 html이다")
    public void homeIsHtmlAttribute() throws Exception {
        Profile profile = new Profile("name", "intro", "email", "github");
        List<Project> projects = new ArrayList<>();
        projects.add(new Project(1L, "name", "intro", "gitUrl", "stack"));
        projects.add(new Project(2L, "name", "intro", "gitUrl", "stack"));
        projects.add(new Project(3L, "name", "intro", "gitUrl", "stack"));

        given(profileService.getProfile()).willReturn(profile);
        given(projectService.getProjects()).willReturn(projects);

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"))
                .andExpect(model().attribute("profile", profile))
                .andExpect(model().attribute("projects", projects));
    }
}
