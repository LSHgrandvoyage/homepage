package com.lee.homepage.dto;

public record Project(
        Long id,
        String name,
        String intro,
        String gitUrl,
        String stack
) {
}
