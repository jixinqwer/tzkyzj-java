package com.vehicle.tzkyzj.repository;

import com.vehicle.tzkyzj.entity.TransportCompany;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransportCompanyRepository extends JpaRepository<TransportCompany, Long> {
    // 可以添加自定义查询方法
}