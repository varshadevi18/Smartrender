package com.smartrender.smartrender.repository;

import com.smartrender.smartrender.entity.UiLayout;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UiLayoutRepository extends JpaRepository<UiLayout, Integer> {
    Optional<UiLayout> findByUserTypeAndDeviceType(String userType, String deviceType);
}
