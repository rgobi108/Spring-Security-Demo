package com.gobi.SpringSecurity.controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class DemoController {

    @GetMapping("public/hello")
    public String publicApi() {
        return "Public API - No Login Required";
    }

    @GetMapping("user/home")
    public String userApi() {
        return "Welcome USER!";
    }

    @GetMapping("admin/dashboard")
    public String adminApi() {
        return "Welcome ADMIN!";
    }
}