package com.finbuddy.backend.service;

import com.finbuddy.backend.model.EconomicIndicator;
import com.finbuddy.backend.repository.EconomicIndicatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class EconomicService {

    @Autowired
    private EconomicIndicatorRepository repository;

    public Map<String, Double> getLatestIndicators() {
        Map<String, Double> map = new HashMap<>();
        repository.findAll().forEach(ind -> map.put(ind.getIndicator(), ind.getValue()));
        return map;
    }

    public void updateIndicator(String indicator, Double value) {
        EconomicIndicator ind = repository.findByIndicator(indicator)
                .orElse(new EconomicIndicator());
        ind.setIndicator(indicator);
        ind.setValue(value);
        ind.setLastUpdated(LocalDate.now());
        repository.save(ind);
    }
}