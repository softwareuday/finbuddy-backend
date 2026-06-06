package com.finbuddy.backend.dto;

public class AskResponse {
    private String answer;

    public AskResponse() {}
    public AskResponse(String answer) { this.answer = answer; }

    // Getter and Setter
    public String getAnswer() { return answer; }
    public void setAnswer(String answer) { this.answer = answer; }
}