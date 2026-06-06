package com.finbuddy.backend.dto;

import java.util.List;

public class AskRequest {
    private String question;
    private List<String> chapterContext;

    // Getters and Setters
    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }
    public List<String> getChapterContext() { return chapterContext; }
    public void setChapterContext(List<String> chapterContext) { this.chapterContext = chapterContext; }
}