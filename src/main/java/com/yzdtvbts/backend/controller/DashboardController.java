package com.yzdtvbts.backend.controller;

import com.yzdtvbts.backend.dto.DashboardDto;
import com.yzdtvbts.backend.service.DashboardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*") // Geliştirme ortamı için
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    public DashboardDto getSummary(@RequestParam Long userId) {
        return dashboardService.getDashboardSummary(userId);
    }
}
