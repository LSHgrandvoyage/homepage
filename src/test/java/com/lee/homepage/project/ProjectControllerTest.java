package com.lee.homepage.project;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatusCode;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProjectController.class)
public class ProjectControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProjectService projectService;

    @Test
    @DisplayName("GET /api/projects/1이 200과 프로젝트 필드들이 JSON으로 온다")
    public void getProjects200() throws Exception {
        Project project = new Project(1L,
                "책담",
                "AI 독서 파트너 앱",
                "https://www.github.com/LSHgrandvoyage/chaekdam-backend-showcase",
                "Spring Boot");
        given(projectService.getProject(1L)).willReturn(project);

        mockMvc.perform(get("/api/projects/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("책담"))
                .andExpect(jsonPath("$.intro").value("AI 독서 파트너 앱"))
                .andExpect(jsonPath("$.gitUrl").value("https://www.github.com/LSHgrandvoyage/chaekdam-backend-showcase"))
                .andExpect(jsonPath("$.stack").value("Spring Boot"));
    }

    @Test
    @DisplayName("GET /api/projects/{존재하지 않는 id}는 404를 던진다")
    public void getProjects404() throws Exception {
        given(projectService.getProject(9999999L)).willThrow(new ResponseStatusException(HttpStatusCode.valueOf(404), "Wrong project id"));

        mockMvc.perform(get("/api/projects/{id}", 9999999L))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET /api/projects 는 모든 프로젝트를 반환한다")
    public void getAllProjects() throws Exception {
        List<Project> projects = new ArrayList<>();
        projects.add(new Project(1L, "1", "1", "1", "1"));
        projects.add(new Project(2L, "2", "2", "2", "2"));
        projects.add(new Project(3L, "3", "3", "3", "3"));

        given(projectService.getProjects()).willReturn(projects);

        mockMvc.perform(get("/api/projects"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(3));
    }
}
