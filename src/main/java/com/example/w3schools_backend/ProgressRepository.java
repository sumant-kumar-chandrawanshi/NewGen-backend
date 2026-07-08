package com.example.w3schools_backend;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProgressRepository extends JpaRepository<Progress, Long> {
	List<Progress> findByUserEmail(String userEmail);
    boolean existsByUserEmailAndTopicId(String userEmail, String topicId); // Long -> String
    void deleteByUserEmailAndTopicId(String userEmail, String topicId);
}