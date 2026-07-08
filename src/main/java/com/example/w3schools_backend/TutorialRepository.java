package com.example.w3schools_backend;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TutorialRepository extends JpaRepository<Tutorial, String> {
    // Basic CRUD operations like findById and findAll are built-in automatically.
	List<Tutorial> findBySubjectContainingIgnoreCaseOrTitleContainingIgnoreCaseOrContentContainingIgnoreCase(
	        String subjectKeyword, String titleKeyword, String contentKeyword
	    );
}
