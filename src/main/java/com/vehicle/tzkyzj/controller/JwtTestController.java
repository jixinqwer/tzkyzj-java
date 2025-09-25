package com.vehicle.tzkyzj.controller;

import com.vehicle.tzkyzj.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class JwtTestController {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    /**
     * 测试 JWT 基本功能
     */
    @GetMapping("/jwt")
    public ResponseEntity<Map<String, Object>> testJwt() {
        Map<String, Object> response = new HashMap<>();

        try {
            // 1. 测试生成 Token
            String testUsername = "test-user-" + System.currentTimeMillis();
            String token = jwtTokenProvider.generateToken(testUsername);

            response.put("success", true);
            response.put("message", "JWT 功能测试通过");
            response.put("timestamp", LocalDateTime.now());
            response.put("testUsername", testUsername);
            response.put("generatedToken", token);
            response.put("tokenLength", token != null ? token.length() : 0);

            // 2. 测试解析 Token
            if (token != null) {
                String usernameFromToken = jwtTokenProvider.getUsernameFromToken(token);
                boolean isValid = jwtTokenProvider.validateToken(token);

                response.put("usernameFromToken", usernameFromToken);
                response.put("isValid", isValid);
                response.put("parseSuccess", testUsername.equals(usernameFromToken));
            } else {
                response.put("error", "Token 生成失败");
                response.put("success", false);
            }

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("success", false);
            response.put("error", "JWT 测试失败: " + e.getMessage());
            response.put("exception", e.getClass().getName());
            return ResponseEntity.status(500).body(response);
        }
    }

    /**
     * 测试 Token 验证功能
     */
    @PostMapping("/jwt/validate")
    public ResponseEntity<Map<String, Object>> validateToken(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();

        try {
            String token = request.get("token");
            if (token == null || token.trim().isEmpty()) {
                response.put("success", false);
                response.put("error", "Token 不能为空");
                return ResponseEntity.badRequest().body(response);
            }

            boolean isValid = jwtTokenProvider.validateToken(token);
            String username = jwtTokenProvider.getUsernameFromToken(token);

            response.put("success", true);
            response.put("isValid", isValid);
            response.put("username", username);
            response.put("timestamp", LocalDateTime.now());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("success", false);
            response.put("error", "Token 验证失败: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    /**
     * 完整的 JWT 工作流程测试
     */
    @GetMapping("/jwt/full")
    public ResponseEntity<Map<String, Object>> fullJwtTest() {
        Map<String, Object> response = new HashMap<>();
        response.put("testName", "完整 JWT 工作流程测试");
        response.put("timestamp", LocalDateTime.now());

        try {
            // 步骤 1: 生成 Token
            String username = "test-user-full";
            String token = jwtTokenProvider.generateToken(username);
            response.put("step1_generateToken", "成功");
            response.put("generatedToken", token);

            // 步骤 2: 验证 Token
            boolean isValid = jwtTokenProvider.validateToken(token);
            response.put("step2_validateToken", isValid ? "成功" : "失败");
            response.put("tokenValid", isValid);

            // 步骤 3: 从 Token 中提取用户名
            String extractedUsername = jwtTokenProvider.getUsernameFromToken(token);
            response.put("step3_extractUsername", "成功");
            response.put("extractedUsername", extractedUsername);
            response.put("usernameMatch", username.equals(extractedUsername));

            // 步骤 4: 测试无效 Token
            boolean invalidTokenValid = jwtTokenProvider.validateToken("invalid-token-123");
            response.put("step4_testInvalidToken", "成功");
            response.put("invalidTokenValid", invalidTokenValid); // 应该为 false

            // 步骤 5: 测试空 Token
            boolean emptyTokenValid = jwtTokenProvider.validateToken("");
            response.put("step5_testEmptyToken", "成功");
            response.put("emptyTokenValid", emptyTokenValid); // 应该为 false

            response.put("overallSuccess", isValid && username.equals(extractedUsername) && !invalidTokenValid && !emptyTokenValid);
            response.put("message", response.get("overallSuccess").equals(true) ?
                    "✅ 所有 JWT 测试通过" : "❌ 部分 JWT 测试失败");

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("overallSuccess", false);
            response.put("error", "完整测试失败: " + e.getMessage());
            response.put("exception", e.getClass().getName());
            return ResponseEntity.status(500).body(response);
        }
    }
}