package com.vignesh.myjavaapp.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProfileController {

    @GetMapping("/")
    public String index(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) return "Hello Guest!";
        return "Hello, " + principal.getAttribute("given_name") + "! You are logged in via FusionAuth.";
    }
}
