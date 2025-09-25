package com.vehicle.tzkyzj.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import java.time.LocalDateTime;

@Controller
public class TestController {
    @GetMapping("/test-thymeleaf")
    public String testThymeleaf(Model model) {
        model.addAttribute("message", "Thymeleaf 正常工作！");
        model.addAttribute("timestamp", LocalDateTime.now());
        return "test"; // 对应 templates/test.html
    }
}
