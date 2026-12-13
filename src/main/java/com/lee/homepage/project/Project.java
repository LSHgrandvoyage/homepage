package com.lee.homepage.project;

public record Project(
        Long id,
        String name,
        String intro,
        String gitUrl,
        String stack
) {
}
