package com.vehicle.tzkyzj.util;

import java.util.Base64;
import java.security.SecureRandom;

public class GenerateJwtSecret {
    public static void main(String[] args) {
        // 生成32字节（256位）密钥 - 这是JWT要求的最小安全长度
        SecureRandom random = new SecureRandom();
        byte[] bytes = new byte[32]; // 256位
        random.nextBytes(bytes);

        // 将字节编码为 Base64 字符串
        String secret = Base64.getEncoder().encodeToString(bytes);

        System.out.println("=== 生成的 JWT Secret ===");
        System.out.println("jwt.secret=" + secret);
        System.out.println("jwt.expiration=86400000");
        System.out.println();

        // 验证信息
        System.out.println("验证信息:");
        System.out.println("Base64字符串长度: " + secret.length() + " 字符");
        System.out.println("原始字节长度: " + bytes.length + " 字节 (" + (bytes.length * 8) + "位)");

        // 验证解码后的长度
        byte[] decoded = Base64.getDecoder().decode(secret);
        System.out.println("解码后字节长度: " + decoded.length + " 字节 (" + (decoded.length * 8) + "位)");

        if (decoded.length >= 32) {
            System.out.println("✓ 密钥长度符合JWT安全要求");
        } else {
            System.out.println("✗ 密钥长度不足！");
        }

        System.out.println();
        System.out.println("请将上述配置复制到 application.properties 文件中");
        System.out.println("并重启应用程序");
    }
}


