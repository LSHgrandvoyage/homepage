package com.lee.homepage;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomepageController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World!";
    }

}
