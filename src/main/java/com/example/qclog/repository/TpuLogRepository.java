package com.example.qclog.repository;

import com.example.qclog.entity.TpuLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TpuLogRepository extends JpaRepository<TpuLog, Long> {
}