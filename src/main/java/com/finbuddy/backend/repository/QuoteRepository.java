package com.finbuddy.backend.repository;

import com.finbuddy.backend.model.Quote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuoteRepository extends JpaRepository<Quote, Long> {
}