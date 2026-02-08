package com.smartrender.smartrender.controller;

import com.smartrender.smartrender.service.UiRenderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ui")
public class UiRenderController {

    private final UiRenderService uiRenderService;

    public UiRenderController(UiRenderService uiRenderService) {
        this.uiRenderService = uiRenderService;
    }

    @GetMapping("/render")
    public String renderUi(
            @RequestParam String userType,
            @RequestParam String deviceType) {

        return uiRenderService.renderLayout(userType, deviceType);
    }
}
