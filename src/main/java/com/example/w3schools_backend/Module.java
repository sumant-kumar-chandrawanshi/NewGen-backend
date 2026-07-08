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
@Table(name = "modules")
@Data
public class Module {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Lob // Large Object map karne ke liye
    @Column(name = "content", nullable = false, columnDefinition = "LONGTEXT")
    private String content; // Isme full study theory store hogi

    @Lob
    @Column(name = "template_code", columnDefinition = "LONGTEXT")
    private String templateCode; // Starter code jo code-editor me pre-populate hoga

    @Column(name = "language_environment", nullable = false, length = 30)
    private String languageEnvironment; // 'HTML', 'JAVA', 'PYTHON'

    @Column(name = "sequence_order", nullable = false)
    private Integer sequenceOrder;

    // Many Modules belong to one Course
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "course_id", nullable = false)
//    private Course course;
}
