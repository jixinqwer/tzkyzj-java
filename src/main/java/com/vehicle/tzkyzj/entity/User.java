package com.vehicle.tzkyzj.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    // 添加缺失的字段
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "phone", nullable = false)
    private String phone;

    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Role role;

    // 添加 role_id 字段映射
    @Column(name = "role_id")
    private Integer roleId;

    @Enumerated(EnumType.STRING)
    private UserStatus status = UserStatus.ACTIVE;

    private Long referenceId;

    private LocalDateTime lastLogin;

    private LocalDateTime createdAt = LocalDateTime.now();

    // 添加缺失的 created_time 字段
    @Column(name = "created_time")
    private LocalDateTime createdTime = LocalDateTime.now();

    // 角色特定字段
    private String idCard;
    private String driverLicense;
    private String licenseNumber;
    private Long transportCompanyId;

    // 在设置角色时自动设置 role_id
    public void setRole(Role role) {
        this.role = role;
        // 根据角色设置对应的 role_id
        if (role != null) {
            switch (role) {
                case ACTUAL_CONTROLLER:
                    this.roleId = 1;
                    break;
                case DRIVER:
                    this.roleId = 2;
                    break;
                case TRANSPORT_COMPANY:
                    this.roleId = 3;
                    break;
                default:
                    this.roleId = 0;
            }
        }
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Role getRole() { return role; }
    // 注意：setRole方法在上面已经重写

    public Integer getRoleId() { return roleId; }
    public void setRoleId(Integer roleId) { this.roleId = roleId; }

    public UserStatus getStatus() { return status; }
    public void setStatus(UserStatus status) { this.status = status; }
    public Long getReferenceId() { return referenceId; }
    public void setReferenceId(Long referenceId) { this.referenceId = referenceId; }
    public LocalDateTime getLastLogin() { return lastLogin; }
    public void setLastLogin(LocalDateTime lastLogin) { this.lastLogin = lastLogin; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getCreatedTime() { return createdTime; }
    public void setCreatedTime(LocalDateTime createdTime) { this.createdTime = createdTime; }

    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }
    public String getDriverLicense() { return driverLicense; }
    public void setDriverLicense(String driverLicense) { this.driverLicense = driverLicense; }
    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    public Long getTransportCompanyId() { return transportCompanyId; }
    public void setTransportCompanyId(Long transportCompanyId) { this.transportCompanyId = transportCompanyId; }
}