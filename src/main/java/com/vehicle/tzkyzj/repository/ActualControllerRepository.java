package com.vehicle.tzkyzj.repository;

import com.vehicle.tzkyzj.entity.ActualController;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ActualControllerRepository extends JpaRepository<ActualController, Long> {
    Optional<ActualController> findByUserId(Long userId);
}