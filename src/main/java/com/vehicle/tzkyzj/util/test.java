package com.vehicle.tzkyzj.util;

import java.util.Base64;

public class test {
    public static void main(String[] args) {
        String[] testKeys = {
                "2/RjWi1otcAWoU3Tou5a6KyYnk24T/FEykQQEkg9cws=",
                "2QBl+O8Ct8FcEcl5gv4cSG9pBkrpUN1hvqLMqHZaD64="
        };

        for (String key : testKeys) {
            try {
                byte[] bytes = Base64.getDecoder().decode(key);
                System.out.println("密钥: " + key);
                System.out.println("字节长度: " + bytes.length);
                System.out.println("位长度: " + (bytes.length * 8));
                System.out.println("满足要求: " + (bytes.length >= 32));
                System.out.println("---");
            } catch (Exception e) {
                System.out.println("密钥 '" + key + "' 解码失败: " + e.getMessage());
            }
        }
    }
}