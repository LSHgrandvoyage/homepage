package com.lee.homepage;

import com.lee.homepage.dto.Profile;
import com.lee.homepage.dto.Project;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class HomepageService {

    private final List<Project> projects = new ArrayList<>();
    private final Profile profile;

    public HomepageService() {
        profile = new Profile(
                "이승현",
                "주니어 개발자",
                "apdrnlsdl2@gmail.com",
                "https://www.github.com/LSHgrandvoyage");

        projects.add(new Project(0L,
                "책담",
                "AI 독서 파트너 앱",
                "https://www.github.com/LSHgrandvoyage/chaekdam-backend-showcase",
                "Spring Boot"));
        projects.add(new Project(1L,
                "팀 지식 정리 자동화",
                "Hermes/LLM Wiki 기반 팀 지식 정리 자동화",
                null,
                "Hermes"));
        projects.add(new Project(2L,
                "AI-generated Animal Image Detection Models and Optimization",
                "AI 생성 동물 이미지 판별 모델 연구",
                "https://github.com/LSHgrandvoyage/AI-generated-animal-images-detector",
                "CNN"));
    }

    public Profile getProfile() {
        return profile;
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
