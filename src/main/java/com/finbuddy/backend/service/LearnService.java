package com.finbuddy.backend.service;

import com.finbuddy.backend.model.Chapter;
import com.finbuddy.backend.model.Quote;
import com.finbuddy.backend.model.Subject;
import com.finbuddy.backend.repository.ChapterRepository;
import com.finbuddy.backend.repository.QuoteRepository;
import com.finbuddy.backend.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LearnService {

    @Autowired
    private ChapterRepository chapterRepository;

    @Autowired
    private QuoteRepository quoteRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    public List<Chapter> getAllChapters() {
        return chapterRepository.findAll(Sort.by(Sort.Direction.ASC, "orderNum"));
    }

    public List<Quote> getAllQuotes() {
        return quoteRepository.findAll();
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }
}