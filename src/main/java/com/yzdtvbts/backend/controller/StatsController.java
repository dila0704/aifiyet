package com.yzdtvbts.backend.controller;

import com.yzdtvbts.backend.dto.StatsResponseDto;
import com.yzdtvbts.backend.service.StatsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/istatistikler")
public class StatsController {

    private final StatsService statsService;

    // Dependency Injection
    public StatsController(StatsService statsService) {
        this.statsService = statsService;
    }

    /**
     * Kullanım (GET): http://localhost:8080/api/istatistikler
     */
    @GetMapping
    public ResponseEntity<StatsResponseDto> getIstatistikler() {
        return ResponseEntity.ok(statsService.getIstatistikler());
    }
}