package com.vehicle.tzkyzj.entity;

public enum Role {
    DRIVER,
    ACTUAL_CONTROLLER,
    TRANSPORT_COMPANY;

    /**
     * 从字符串安全转换为Role枚举
     */
    public static Role fromString(String roleStr) {
        if (roleStr == null) {
            return null;
        }
        try {
            return Role.valueOf(roleStr.toUpperCase().trim());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}