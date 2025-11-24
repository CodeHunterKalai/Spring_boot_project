package com.backend_project.backend_project.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import com.backend_project.backend_project.dto.SignupRequest;
import com.backend_project.backend_project.dto.LoginRequest;
import com.backend_project.backend_project.dto.OtpVerifyRequest;
import com.backend_project.backend_project.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/request-signup")
    public ResponseEntity<?> requestSignup(@RequestBody SignupRequest req) {
        return authService.requestSignup(req);
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody OtpVerifyRequest req) {
        return authService.verifyOtp(req.email, req.otp);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        return authService.login(req);
    }
}
