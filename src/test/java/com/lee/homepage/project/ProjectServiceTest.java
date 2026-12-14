package com.lee.homepage.project;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ProjectServiceTest {

    private final ProjectService projectService = new ProjectService();

    @Test
    @DisplayName("프로젝트 목록 조회는 프로젝트 개수만큼 돌려준다")
    public void projectReturn() {
        List<Project> project = projectService.getProjects();
        assertThat(project.size()).isEqualTo(3);
    }

    @Test
    @DisplayName("있는 id로 프로젝트를 찾으면 해당 id의 프로젝트를 돌려준다")
    public void projectReturnByExistId() {
        assertThat(projectService.getProject(1L).id()).isEqualTo(1L);
        assertThat(projectService.getProject(2L).id()).isEqualTo(2L);
        assertThat(projectService.getProject(3L).id()).isEqualTo(3L);
    }

    @Test
    @DisplayName("없는 id로 프로젝트를 찾으면 예외를 던진다")
    public void projectReturnByNotExistId() {
        assertThatThrownBy(() -> projectService.getProject(-1L))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("Wrong project id");
    }

    @Test
    @DisplayName("돌려받은 프로젝트 목록을 수정하려하면 오류가 발생한다")
    public void returnProjectModifyError() {
        List<Project> projects = projectService.getProjects();
        assertThatThrownBy(() -> projects.add(new Project(4L, "test", "test", "test", "test")))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
