package com.finbuddy.backend.repository;

import com.finbuddy.backend.model.Chapter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChapterRepository extends JpaRepository<Chapter, Long> {
}