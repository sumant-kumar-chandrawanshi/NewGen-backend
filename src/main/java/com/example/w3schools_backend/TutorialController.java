package com.example.w3schools_backend;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tutorials")
@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*")
public class TutorialController {

    @Autowired
    private TutorialRepository tutorialRepository;

    @GetMapping // Jab React se GET request aayegi, toh ye function chalega
    public List<Tutorial> getAllTutorials() {
        return tutorialRepository.findAll(); // Database se data lakar React ko dega
    }
    
    
    
 // Navbar Search Bar ke liye Endpoint
    @GetMapping("/search")
    public List<Tutorial> searchTutorials(@RequestParam String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return List.of(); // Agar search box khali hai toh empty list return karein
        }
        
        // Ek hi keyword ko teeno fields (Subject, Title, Content) mein check karenge
        return tutorialRepository.findBySubjectContainingIgnoreCaseOrTitleContainingIgnoreCaseOrContentContainingIgnoreCase(
            keyword, keyword, keyword
        );
    }
    
    
    
    @PostMapping("/add")
    public ResponseEntity<?> addTutorial(@RequestBody Tutorial tutorial) {
        // Validation checks
        if (tutorial.getId() == null || tutorial.getId().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Error: Topic Slug ID is required!"));
        }
        if (tutorial.getSubject() == null || tutorial.getSubject().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Error: Subject category code is required!"));
        }

        // Subject uppercase alignment for exact match filtering mapping
        tutorial.setSubject(tutorial.getSubject().toUpperCase());

        // Save into MySQL Workbench Database Engine
        Tutorial savedTutorial = tutorialRepository.save(tutorial);

        return ResponseEntity.ok(Map.of(
            "message", "Tutorial added successfully inside MySQL!",
            "tutorial", savedTutorial
        ));
    }
}
