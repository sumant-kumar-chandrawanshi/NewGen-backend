package com.example.w3schools_backend;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class AdminController {

    private final UserRepository userRepository;

    public AdminController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 1. Get All Registered Users List
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    // 2. Add New Topic/Tutorial Content
    @PostMapping("/add-tutorial")
    public ResponseEntity<?> addTutorial(@RequestBody Map<String, String> payload) {
        String subject = payload.get("subject");
        String title = payload.get("title");
        String content = payload.get("content");

        // Yahan aap apne TutorialRepository mein data save karne ka logic likhenge
        System.out.println("Adding tutorial for: " + subject + " - " + title);
        
        return ResponseEntity.ok(Map.of("message", "Tutorial added successfully by Admin!"));
    }
}
