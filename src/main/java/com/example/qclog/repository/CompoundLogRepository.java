package com.example.qclog.repository;

import com.example.qclog.entity.CompoundLog;
import com.example.qclog.entity.TireLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompoundLogRepository extends JpaRepository<CompoundLog, Long> {
}