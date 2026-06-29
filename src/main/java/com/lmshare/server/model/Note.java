package com.lmshare.server.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Note {

    private String id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private String deviceOrigin;

    // Default constructor (needed by Spring/Jackson)
    public Note() {
    }

    // Constructor for creating a brand new note
    public Note(String title, String content, String deviceOrigin) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.content = content;
        this.createdAt = LocalDateTime.now();
        this.deviceOrigin = deviceOrigin;
    }

    // Getters and Setters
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getDeviceOrigin() {
        return deviceOrigin;
    }

    public void setDeviceOrigin(String deviceOrigin) {
        this.deviceOrigin = deviceOrigin;
    }
}