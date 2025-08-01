package com.example.qclog.service;

import com.example.qclog.dto.QcLogDto;
import com.example.qclog.entity.QcLog;
import com.example.qclog.repository.QcLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class QcLogService {

    private final QcLogRepository repository;

    public void save(QcLogDto dto) {
        QcLog entity = new QcLog();
        entity.setTitle(dto.getTitle());
        entity.setAuthor(dto.getAuthor());
        entity.setDate(LocalDate.parse(dto.getDate()));

        // ✨ 개별 항목 저장
        entity.setMachine(dto.getMachine());
        entity.setProduct(dto.getProduct());
        entity.setInjectTemp(dto.getInjectTemp());
        entity.setMoldTemp(dto.getMoldTemp());
        entity.setCuringtime(dto.getCuringtime());
        entity.setStrength(dto.getStrength());
        entity.setElongation(dto.getElongation());
        entity.setModulus(dto.getModulus());

        System.out.println("🧾 저장할 Entity: " + entity);
        repository.save(entity);
        System.out.println("✅ 저장 완료!");
    }

}


