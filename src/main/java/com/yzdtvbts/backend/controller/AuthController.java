package com.yzdtvbts.backend.controller;

import com.yzdtvbts.backend.config.SessionConstants;
import com.yzdtvbts.backend.dto.LoginRequestDto;
import com.yzdtvbts.backend.dto.RegisterRequestDto;
import com.yzdtvbts.backend.dto.UserResponseDto;
import com.yzdtvbts.backend.entity.Kullanici;
import com.yzdtvbts.backend.exception.ApiException;
import com.yzdtvbts.backend.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(@RequestBody RegisterRequestDto request, HttpSession session) {
        Kullanici kullanici = authService.register(request);
        session.setAttribute(SessionConstants.USER_ID, kullanici.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(new UserResponseDto(kullanici));
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> login(@RequestBody LoginRequestDto request, HttpSession session) {
        Kullanici kullanici = authService.login(request);
        session.setAttribute(SessionConstants.USER_ID, kullanici.getId());
        return ResponseEntity.ok(new UserResponseDto(kullanici));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> me(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        Long userId = session != null ? (Long) session.getAttribute(SessionConstants.USER_ID) : null;
        if (userId == null) {
            throw ApiException.unauthorized("Oturum açılmamış.");
        }
        Kullanici kullanici = authService.getById(userId);
        return ResponseEntity.ok(new UserResponseDto(kullanici));
    }
}
