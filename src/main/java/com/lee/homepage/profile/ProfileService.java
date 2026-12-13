package com.lee.homepage.profile;

import org.springframework.stereotype.Service;

@Service
public class ProfileService {

    private final Profile profile;

    public ProfileService() {
        profile = new Profile(
                "이승현",
                "주니어 개발자",
                "apdrnlsdl2@gmail.com",
                "https://www.github.com/LSHgrandvoyage");
    }

    public Profile getProfile() {
        return profile;
    }
}
