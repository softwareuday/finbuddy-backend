package com.finbuddy.backend.repository;

import com.finbuddy.backend.model.EconomicIndicator;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EconomicIndicatorRepository extends JpaRepository<EconomicIndicator, Long> {
    Optional<EconomicIndicator> findByIndicator(String indicator);
}