package com.lee.homepage.project;

import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectService {

    private final List<Project> projects = new ArrayList<>();

    public ProjectService() {
        projects.add(new Project(1L,
                "책담",
                "AI 독서 파트너 앱",
                "https://www.github.com/LSHgrandvoyage/chaekdam-backend-showcase",
                "Spring Boot"));
        projects.add(new Project(2L,
                "팀 지식 정리 자동화",
                "Hermes/LLM Wiki 기반 팀 지식 정리 자동화",
                null,
                "Hermes"));
        projects.add(new Project(3L,
                "AI-generated Animal Image Detection Models and Optimization",
                "AI 생성 동물 이미지 판별 모델 연구",
                "https://github.com/LSHgrandvoyage/AI-generated-animal-images-detector",
                "CNN"));
    }

    public List<Project> getProjects() {
        return List.copyOf(projects);
    }

    public Project getProject(Long id) {
        for (Project pro : projects) {
            if (id.equals(pro.id())) {
                return pro;
            }
        }
        throw new ResponseStatusException(HttpStatusCode.valueOf(404), "Wrong project id");
    }
}
