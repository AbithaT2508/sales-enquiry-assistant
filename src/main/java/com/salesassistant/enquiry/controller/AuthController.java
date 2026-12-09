package com.salesassistant.enquiry.controller;
import com.salesassistant.enquiry.entity.User;
import com.salesassistant.enquiry.service.AuthenticationService;
import com.salesassistant.enquiry.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.salesassistant.enquiry.entity.UserRole;
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationService authenticationService;
    private final JwtService jwtService;

    public AuthController(
            AuthenticationService authenticationService,
            JwtService jwtService) {
        this.authenticationService = authenticationService;
        this.jwtService = jwtService;
    }
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user) {

        if (authenticationService.findUserByEmail(user.getEmail()) != null) {
            return ResponseEntity.badRequest()
                    .body("Email already registered");
        }

        user.setRole(UserRole.SALESPERSON);
        user.setActive(true);

        authenticationService.registerUser(user);

        return ResponseEntity.ok("User registered successfully");
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user) {

        User authenticatedUser = authenticationService.authenticateUser(
                user.getEmail(),
                user.getPassword()
        );

        String token = jwtService.generateToken(authenticatedUser);

        return ResponseEntity.ok(token);
    }
}
