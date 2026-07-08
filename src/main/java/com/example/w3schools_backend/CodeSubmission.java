package com.example.w3schools_backend;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "code_submissions")
@Data
public class CodeSubmission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    @Column(name = "submitted_code", nullable = false, columnDefinition = "LONGTEXT")
    private String submittedCode;

    @Column(name = "compile_status", nullable = false, length = 30)
    private String compileStatus; // 'SUCCESS', 'COMPILATION_ERROR', 'TIMEOUT_ERROR'

    @Lob
    @Column(name = "execution_output", columnDefinition = "LONGTEXT")
    private String executionOutput; // Console terminal ka total textual array output

    @Column(name = "recorded_timestamp", nullable = false)
    private Long recordedTimestamp; // System.currentTimeMillis() Epoch epoch timestamp

    // Many Submissions belong to one Student
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Many Submissions belong to one Lesson Module
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "module_id", nullable = false)
    private Module module;
}
