package com.finbuddy.backend.controller;

import com.finbuddy.backend.dto.AskRequest;
import com.finbuddy.backend.dto.AskResponse;
import com.finbuddy.backend.model.Chapter;
import com.finbuddy.backend.model.Quote;
import com.finbuddy.backend.model.Subject;
import com.finbuddy.backend.service.LearnService;
import com.finbuddy.backend.service.OpenAiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/learn")
public class LearnController {

    @Autowired
    private LearnService learnService;

    @Autowired
    private OpenAiService openAiService;

    @GetMapping("/chapters")
    public List<Chapter> getChapters() {
        return learnService.getAllChapters();
    }

    @GetMapping("/quotes")
    public List<Quote> getQuotes() {
        return learnService.getAllQuotes();
    }

    @GetMapping("/subjects")
    public List<Subject> getSubjects() {
        return learnService.getAllSubjects();
    }

    @PostMapping("/ask")
    public AskResponse askQuestion(@RequestBody AskRequest request) {
        String answer = openAiService.askQuestion(request.getQuestion(), request.getChapterContext());
        return new AskResponse(answer);
    }
}