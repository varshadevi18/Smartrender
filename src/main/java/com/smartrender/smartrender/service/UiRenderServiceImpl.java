package com.smartrender.smartrender.service;

import com.smartrender.smartrender.entity.UiLayout;
import com.smartrender.smartrender.repository.UiLayoutRepository;
import org.springframework.stereotype.Service;

@Service
public class UiRenderServiceImpl implements UiRenderService {

    private final UiLayoutRepository repository;

    public UiRenderServiceImpl(UiLayoutRepository repository) {
        this.repository = repository;
    }

    @Override
    public String renderLayout(String userType, String deviceType) {

        // Find layout by userType and deviceType; return layoutContent or default
        return repository
                .findByUserTypeAndDeviceType(userType, deviceType)
                .map(UiLayout::getLayoutContent)   // <-- use layoutContent getter
                .orElse("Default layout");          // fallback
    }
}
