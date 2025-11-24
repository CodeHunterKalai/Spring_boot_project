package com.backend_project.backend_project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.backend_project.backend_project.dto.SignupRequest;
import com.backend_project.backend_project.dto.LoginRequest;
import com.backend_project.backend_project.model.User;
import com.backend_project.backend_project.model.verification;
import com.backend_project.backend_project.repo.UserRepo;
import com.backend_project.backend_project.repo.VerificationRepo;
import com.backend_project.backend_project.security.JwtUtil;
import org.springframework.http.ResponseEntity;

import java.util.Random;

@Service
public class AuthService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private VerificationRepo verificationRepo;

    @Autowired
    private emailService emailService;

    @Autowired
    private JwtUtil jwtUtil;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    private final Random random = new Random();

    public ResponseEntity<?> requestSignup(SignupRequest req) {
        if (userRepo.findByEmail(req.email) != null) {
            return ResponseEntity.badRequest().body("Email already registered");
        }

        if (req.password == null || !req.password.equals(req.confirmPassword)) {
            return ResponseEntity.badRequest().body("Passwords do not match");
        }

        // create or update existing verification for this email
        verification v = verificationRepo.findByEmail(req.email);
        if (v == null)
            v = new verification();

        String otp = String.valueOf(100000 + random.nextInt(900000)); // 6-digit

        v.setName(req.name);
        v.setEmail(req.email);
        v.setPassword(encoder.encode(req.password)); // hash and store temporarily
        v.setOtp(otp);
        v.setExpiresAt(System.currentTimeMillis() + 5 * 60 * 1000); // 5 minutes

        verificationRepo.save(v);

        emailService.sendOtp(req.email, otp);
        return ResponseEntity.ok("OTP sent");
    }

    public ResponseEntity<?> verifyOtp(String email, String otp) {
        verification v = verificationRepo.findByEmail(email);
        if (v == null)
            return ResponseEntity.badRequest().body("No pending signup for this email");

        if (System.currentTimeMillis() > v.getExpiresAt()) {
            verificationRepo.delete(v);
            return ResponseEntity.badRequest().body("OTP expired");
        }
        if (!v.getOtp().equals(otp)) {
            return ResponseEntity.badRequest().body("Invalid OTP");
        }

        // create user
        User user = new User(v.getName(), v.getEmail(), v.getPassword(), true);
        userRepo.save(user);

        // clear verification
        verificationRepo.delete(v);

        return ResponseEntity.ok("Signup successful");
    }

    public ResponseEntity<?> login(LoginRequest req) {
        User user = userRepo.findByEmail(req.email);
        if (user == null)
            return ResponseEntity.badRequest().body("User not found");

        if (!encoder.matches(req.password, user.getPassword())) {
            return ResponseEntity.badRequest().body("Invalid password");
        }

        // generate JWT
        String token = jwtUtil.generateToken(user.getEmail());
        return ResponseEntity.ok(new com.backend_project.backend_project.dto.LoginResponse("Login successful", token));
    }
}
