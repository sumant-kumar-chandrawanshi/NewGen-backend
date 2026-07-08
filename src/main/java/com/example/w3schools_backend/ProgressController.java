package com.example.w3schools_backend;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/api/progress")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class ProgressController {
 
    private final ProgressRepository progressRepository;

    public ProgressController(ProgressRepository progressRepository) {
        this.progressRepository = progressRepository;
    }

    // 1. Mark a topic as completed
    @PostMapping("/toggle")
    @Transactional
    public ResponseEntity<?> toggleTopicProgress(@RequestBody Map<String, Object> payload) {
        String email = (String) payload.get("email");
        String topicId = payload.get("topicId").toString(); // 💻 Direct String read karein, parsing ki zaroorat nahi hai
        String subject = ((String) payload.get("subject")).toUpperCase();

        if (progressRepository.existsByUserEmailAndTopicId(email, topicId)) {
            progressRepository.deleteByUserEmailAndTopicId(email, topicId);
            return ResponseEntity.ok(Map.of("status", "REMOVED", "message", "Topic marked as incomplete"));
        } else {
            Progress progress = new Progress();
            progress.setUserEmail(email);
            progress.setTopicId(topicId); // Ab yeh safely String store karega
            progress.setSubject(subject);
            progress.setCompletedAt(LocalDateTime.now());
            progressRepository.save(progress);
            return ResponseEntity.ok(Map.of("status", "COMPLETED", "message", "Topic marked as completed!"));
        }
    }

    // 2. Get all completed topic IDs and summary for a user
    @GetMapping("/user/{email}")
    public ResponseEntity<?> getUserProgressSummary(@PathVariable String email) {
        List<Progress> records = progressRepository.findByUserEmail(email);
        return ResponseEntity.ok(records);
    }
}
