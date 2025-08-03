package com.example.controller;

import com.example.model.SpinResult;
import com.example.service.SlotService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/slot")
@RequiredArgsConstructor
public class SlotController {

    private final SlotService slotService;

    @PostMapping("/spin")
    public SpinResult spin() {
        return slotService.spin();
    }
    @PostMapping("/restart")
    public void restart(HttpSession session) {
        session.invalidate();
    }
}
