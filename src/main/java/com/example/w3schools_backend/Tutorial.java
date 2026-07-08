package com.example.w3schools_backend;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tutorials")
@Data // Generates getters, setters, and toString automatically
public class Tutorial {

    @Id
    private String id; // e.g., "html-intro"
    
    private String title;
    
    @Column(columnDefinition = "TEXT") // Allows storing large chunks of HTML/Markdown content
    private String content;

    @Column(columnDefinition = "TEXT")
    private String defaultHtml;

    @Column(columnDefinition = "TEXT")
    private String defaultCss;

    @Column(columnDefinition = "TEXT")
    private String defaultJs;
    
    private String subject; // e.g., "HTML", "CSS", "JS", "PYTHON"

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getDefaultHtml() {
		return defaultHtml;
	}

	public void setDefaultHtml(String defaultHtml) {
		this.defaultHtml = defaultHtml;
	}

	public String getDefaultCss() {
		return defaultCss;
	}

	public void setDefaultCss(String defaultCss) {
		this.defaultCss = defaultCss;
	}

	public String getDefaultJs() {
		return defaultJs;
	}

	public void setDefaultJs(String defaultJs) {
		this.defaultJs = defaultJs;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}
}
