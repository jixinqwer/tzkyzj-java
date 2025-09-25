package com.vehicle.tzkyzj.service;

import com.vehicle.tzkyzj.dto.AuthResponse;
import com.vehicle.tzkyzj.dto.LoginRequest;
import com.vehicle.tzkyzj.dto.RegisterRequest;
import com.vehicle.tzkyzj.entity.*;
import com.vehicle.tzkyzj.repository.*;
import com.vehicle.tzkyzj.security.JwtTokenProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final TransportCompanyRepository companyRepository;
    private final ActualControllerRepository controllerRepository;
    private final DriverRepository driverRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;

    public AuthService(UserRepository userRepository,
                       TransportCompanyRepository companyRepository,
                       ActualControllerRepository controllerRepository,
                       DriverRepository driverRepository,
                       PasswordEncoder passwordEncoder,
                       JwtTokenProvider tokenProvider) {
        this.userRepository = userRepository;
        this.companyRepository = companyRepository;
        this.controllerRepository = controllerRepository;
        this.driverRepository = driverRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        try {
            // 检查用户名是否已存在
            if (userRepository.existsByUsername(request.getUsername())) {
                return new AuthResponse(null, null, null, null, "用户名已存在");
            }

            // 验证和转换角色
            Role role;
            try {
                String roleStr = request.getRole().toUpperCase().trim();
                role = Role.valueOf(roleStr);
            } catch (IllegalArgumentException e) {
                return new AuthResponse(null, null, null, null, "不支持的用户角色: " + request.getRole());
            }

            // 创建用户 - 修复：设置所有必要字段
            User user = new User();
            user.setUsername(request.getUsername());
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            user.setName(request.getName());
            user.setPhone(request.getPhone());
            user.setEmail(request.getEmail());

            // 设置角色（会自动设置role_id）
            user.setRole(role);
            user.setStatus(UserStatus.ACTIVE);

            User savedUser = userRepository.save(user);

            // 根据角色创建对应的详细信息
            String displayName = "";

            switch (role) {
                case TRANSPORT_COMPANY:
                    TransportCompany company = new TransportCompany();
                    company.setCompanyName(request.getCompanyName() != null ?
                            request.getCompanyName() : request.getName());
                    company.setLicenseNumber(request.getLicenseNumber());
                    company.setContactPerson(request.getName());
                    company.setPhone(request.getPhone());
                    TransportCompany savedCompany = companyRepository.save(company);

                    user.setReferenceId(savedCompany.getId());
                    displayName = savedCompany.getCompanyName();
                    break;

                case ACTUAL_CONTROLLER:
                    ActualController controller = new ActualController();
                    controller.setUser(savedUser);
                    controller.setName(request.getName());
                    controller.setIdCard(request.getIdCard());
                    controller.setPhone(request.getPhone());

                    if (request.getTransportCompanyId() != null) {
                        Long companyId = request.getTransportCompanyId().longValue();
                        Optional<TransportCompany> companyOpt = companyRepository.findById(companyId);
                        if (companyOpt.isPresent()) {
                            controller.setTransportCompany(companyOpt.get());
                        }
                    }
                    ActualController savedController = controllerRepository.save(controller);

                    user.setReferenceId(savedController.getId());
                    displayName = savedController.getName();
                    break;

                case DRIVER:
                    Driver driver = new Driver();
                    driver.setUser(savedUser);
                    driver.setName(request.getName());
                    driver.setDriverLicense(request.getDriverLicense());
                    driver.setPhone(request.getPhone());
                    Driver savedDriver = driverRepository.save(driver);

                    user.setReferenceId(savedDriver.getId());
                    displayName = savedDriver.getName();
                    break;

                default:
                    throw new RuntimeException("不支持的用户角色: " + role);
            }

            // 更新用户的referenceId
            userRepository.save(user);

            String token = tokenProvider.generateToken(user.getUsername());
            return new AuthResponse(token, user.getUsername(), user.getRole(), displayName, "注册成功");

        } catch (Exception e) {
            e.printStackTrace(); // 添加日志以便调试
            return new AuthResponse(null, null, null, null, "注册失败: " + e.getMessage());
        }
    }

    public AuthResponse login(LoginRequest request) {
        try {
            Optional<User> userOptional = userRepository.findByUsername(request.getUsername());

            if (userOptional.isEmpty() || !passwordEncoder.matches(request.getPassword(), userOptional.get().getPassword())) {
                return new AuthResponse(null, null, null, null, "用户名或密码错误");
            }

            User user = userOptional.get();

            // 状态检查
            if (user.getStatus() != UserStatus.ACTIVE) {
                return new AuthResponse(null, null, null, null, "账户状态异常，无法登录");
            }

            // 更新最后登录时间
            user.setLastLogin(LocalDateTime.now());
            userRepository.save(user);

            String name = getUserDisplayName(user);

            String token = tokenProvider.generateToken(user.getUsername());
            return new AuthResponse(token, user.getUsername(), user.getRole(), name, "登录成功");

        } catch (Exception e) {
            return new AuthResponse(null, null, null, null, "登录失败: " + e.getMessage());
        }
    }

    private String getUserDisplayName(User user) {
        try {
            switch (user.getRole()) {
                case DRIVER:
                    Optional<Driver> driverOpt = driverRepository.findByUserId(user.getId());
                    return driverOpt.map(Driver::getName).orElse(user.getUsername());
                case ACTUAL_CONTROLLER:
                    Optional<ActualController> controllerOpt = controllerRepository.findByUserId(user.getId());
                    return controllerOpt.map(ActualController::getName).orElse(user.getUsername());
                case TRANSPORT_COMPANY:
                    if (user.getReferenceId() != null) {
                        Optional<TransportCompany> companyOpt = companyRepository.findById(user.getReferenceId());
                        return companyOpt.map(TransportCompany::getCompanyName).orElse(user.getUsername());
                    }
                    return user.getUsername();
                default:
                    return user.getUsername();
            }
        } catch (Exception e) {
            return user.getUsername();
        }
    }
}