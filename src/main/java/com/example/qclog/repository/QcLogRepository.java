package com.example.qclog.repository;

import com.example.qclog.entity.QcLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QcLogRepository extends JpaRepository<QcLog, Long> {

}