package com.vehicle.tzkyzj.controller;

import com.vehicle.tzkyzj.dto.AuthResponse;
import com.vehicle.tzkyzj.dto.LoginRequest;
import com.vehicle.tzkyzj.dto.RegisterRequest;
import com.vehicle.tzkyzj.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/login")
    public String loginPage(@RequestParam(value = "error", required = false) String error,
                            @RequestParam(value = "logout", required = false) String logout,
                            @RequestParam(value = "registered", required = false) Boolean registered,
                            Model model) {
        if (error != null) {
            model.addAttribute("error", "用户名或密码错误！");
        }
        if (logout != null) {
            model.addAttribute("message", "您已成功退出系统！");
        }
        if (registered != null && registered) {
            model.addAttribute("message", "注册成功，请登录！");
        }
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("roles", Arrays.asList(
                new RoleInfo("DRIVER", "司机"),
                new RoleInfo("ACTUAL_CONTROLLER", "实际控制人"),
                new RoleInfo("TRANSPORT_COMPANY", "运输公司")
        ));
        model.addAttribute("registerRequest", new RegisterRequest()); // 添加空对象用于表单绑定
        return "register";
    }

    // 内部类用于前端显示角色信息
    public static class RoleInfo {
        private String value;
        private String chineseName;

        public RoleInfo(String value, String chineseName) {
            this.value = value;
            this.chineseName = chineseName;
        }

        public String getValue() { return value; }
        public String getChineseName() { return chineseName; }
    }

    // API 登录接口
    @PostMapping("/api/login")
    @ResponseBody
    public ResponseEntity<AuthResponse> loginApi(@RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    // 页面表单登录
    @PostMapping("/login")
    public String loginForm(@RequestParam String username,
                            @RequestParam String password,
                            Model model) {
        LoginRequest request = new LoginRequest();
        request.setUsername(username);
        request.setPassword(password);

        AuthResponse response = authService.login(request);

        if (response.getToken() != null) {
            return "redirect:/dashboard";
        } else {
            model.addAttribute("error", response.getMessage());
            return "login";
        }
    }

    // API 注册接口
    @PostMapping("/api/register")
    @ResponseBody
    public ResponseEntity<AuthResponse> registerApi(@RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.ok(response);
    }

    // 页面表单注册
    @PostMapping("/register")
    public String registerForm(@ModelAttribute RegisterRequest request, Model model) {
        AuthResponse response = authService.register(request);

        if (response.getToken() != null) {
            return "redirect:/auth/login?registered=true";
        } else {
            model.addAttribute("error", response.getMessage());
            model.addAttribute("roles", Arrays.asList(
                    new RoleInfo("DRIVER", "司机"),
                    new RoleInfo("ACTUAL_CONTROLLER", "实际控制人"),
                    new RoleInfo("TRANSPORT_COMPANY", "运输公司")
            ));
            model.addAttribute("registerRequest", request); // 保留用户输入
            return "register";
        }
    }
}