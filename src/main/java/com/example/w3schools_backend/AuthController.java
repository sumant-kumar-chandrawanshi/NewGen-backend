package com.example.w3schools_backend;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
// Solution 1 application: Specific React port standard binding
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class AuthController {

    private final UserRepository userRepository;

    // Constructor Injection (Recommended over @Autowired)
    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * 1. SIGNUP / REGISTER ENDPOINT
     * URL: POST http://localhost:8080/api/auth/signup
     */
    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        // Validation: Check if email already registered in Database
        if (userRepository.existsById(user.getEmail())) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("message", "Error: Email is already registered!"));
        }

        // Set default system role if not provided in request payload
        if (user.getRole() == null || user.getRole().trim().isEmpty()) {
            user.setRole("USER");
        } else {
            user.setRole(user.getRole().toUpperCase());
        }

        // Save entity to MySQL database
        User savedUser = userRepository.save(user);

        // Clear password from return payload for security reasons
        savedUser.setPassword(null);

        return ResponseEntity.ok(Map.of(
                "message", "Registration successful!",
                "user", savedUser
        ));
    }

    /**
     * 2. LOGIN / AUTHENTICATION ENDPOINT
     * URL: POST http://localhost:8080/api/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");

        // Input payload check
        if (email == null || password == null) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("message", "Error: Email and Password are required!"));
        }

        // Search user in database
        Optional<User> userOpt = userRepository.findById(email);

        // Match record details
        if (userOpt.isPresent()) {
            User foundUser = userOpt.get();
            
            // Raw text verification mapping matches pattern
            if (foundUser.getPassword().equals(password)) {
                
                // Clear password from final object mapping before returning response
                foundUser.setPassword(null);
                
                return ResponseEntity.ok(Map.of(
                        "message", "Login successful!",
                        "user", foundUser
                ));
            }
        }

        // Return 401 Unauthorized status if credentials fail
        return ResponseEntity
                .status(401)
                .body(Map.of("message", "Invalid email or password mismatch!"));
    }
}