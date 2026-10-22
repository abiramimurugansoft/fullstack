package com.msoft.correncyconverter.controller;

import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class UserController {

    @GetMapping("/user-info")
    public Map<String,Object>
    User(@AuthenticationPrincipal OAuth2User principal){
        System.out.println(principal.getAttributes());
        return principal.getAttributes();

    }
}
