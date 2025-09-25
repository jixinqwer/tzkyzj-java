package com.vehicle.tzkyzj.dto;

public class RegisterRequest {
    private String username;
    private String password;
    private String role;
    private String name;
    private String phone;
    private String email; // 添加email字段
    private String idCard;
    private String driverLicense;
    private String companyName;
    private String licenseNumber;
    private Integer transportCompanyId;

    // getters and setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }
    public String getDriverLicense() { return driverLicense; }
    public void setDriverLicense(String driverLicense) { this.driverLicense = driverLicense; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    public Integer getTransportCompanyId() { return transportCompanyId; }
    public void setTransportCompanyId(Integer transportCompanyId) { this.transportCompanyId = transportCompanyId; }
}