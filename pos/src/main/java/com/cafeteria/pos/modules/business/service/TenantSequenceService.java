package com.cafeteria.pos.modules.business.service;

import com.cafeteria.pos.modules.business.entity.TenantSequence;
import com.cafeteria.pos.modules.business.repository.TenantSequenceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class TenantSequenceService {

    private final TenantSequenceRepository repository;

    public TenantSequenceService(TenantSequenceRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public TenantSequence getSequence(Long tenantId, String sequenceName){
        return  repository
                .findForUpdate(tenantId, sequenceName)
                .orElseGet(() -> createSequence(tenantId, sequenceName));
    }

    @Transactional
    public Long next(TenantSequence seq) {

        long nextValue = seq.getCurrentValue() + 1;
        seq.setCurrentValue(nextValue);

        repository.save(seq);

        return nextValue;
    }

    // =========================
    // FORMAT NUMBER
    // =========================
    public String format(String type, long value, String prefix) {

        if (prefix == null || prefix.isBlank()) {
            prefix = type.substring(0, 3).toUpperCase();
        }

        String number;

        if (value < 10) {
            number = "0" + value;
        } else {
            number = String.valueOf(value);
        }

        return prefix + number;
    }

    // =========================
    // CREATE IF NOT EXISTS
    // =========================
    private TenantSequence createSequence(Long tenantId, String name) {

        TenantSequence seq = new TenantSequence();
        seq.setTenantId(tenantId);
        seq.setSequenceName(name);
        seq.setCurrentValue(0L);
        seq.setPrefix(name.substring(0, 3).toUpperCase());

        return repository.save(seq);
    }
}
