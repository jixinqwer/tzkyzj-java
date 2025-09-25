package com.vehicle.tzkyzj.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "redirect:/auth/login";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }

    @GetMapping("/driver/dashboard")
    public String driverDashboard() {
        return "driver/dashboard";
    }

    @GetMapping("/controller/dashboard")
    public String controllerDashboard() {
        return "controller/dashboard";
    }

    @GetMapping("/company/dashboard")
    public String companyDashboard() {
        return "company/dashboard";
    }
}
