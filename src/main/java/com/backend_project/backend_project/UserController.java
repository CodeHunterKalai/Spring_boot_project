package com.backend_project.backend_project;

import com.backend_project.backend_project.dto.LoginRequest;
import com.backend_project.backend_project.dto.LoginResponse;
import com.backend_project.backend_project.dto.SignupRequest;
import com.backend_project.backend_project.model.User;
import com.backend_project.backend_project.repo.UserRepo;
import com.backend_project.backend_project.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/user-legacy")
@CrossOrigin
public class UserController {

    @Autowired
    private UserRepo repo;

    @Autowired
    private JwtUtil jwtUtil;


    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @PostMapping("/signup")
    public String signup(@RequestBody SignupRequest req) {

        if (repo.findByEmail(req.email) != null) {
            return "Email already exists";
        }

        User user = new User(
                req.name,
                req.email,
                encoder.encode(req.password)
        );

        repo.save(user);
        return "Signup successful";
    }

@PostMapping("/login")
public Object login(@RequestBody LoginRequest req) {

    User user = repo.findByEmail(req.email);

    if (user == null) {
        return "User not found";
    }

    if (!encoder.matches(req.password, user.getPassword())) {
        return "Invalid password";
    }

    // Generate JWT
    String token = jwtUtil.generateToken(user.getEmail());

    return new LoginResponse("Login successful", token);
}


}
