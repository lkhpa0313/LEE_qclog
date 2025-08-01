package com.example.qclog.service;

import com.example.qclog.dto.TpuLogDto;
import com.example.qclog.entity.TpuLog;
import com.example.qclog.repository.TpuLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TpuLogService {

    private final TpuLogRepository repository;

    public TpuLogDto save(TpuLogDto dto) {
        TpuLog entity = new TpuLog();
        entity.setProduction_quantity(dto.getProduction_quantity());
        entity.setValve_defect(dto.getValve_defect());
        entity.setWelding_defect(dto.getWelding_defect());
        entity.setInspection_defect(dto.getInspection_defect());
        entity.setDefective_quantity(dto.getDefective_quantity());
        entity.setCompletion_quantity(dto.getCompletion_quantity());
        entity.setAuthor(dto.getAuthor());
        entity.setDate(LocalDate.parse(dto.getDate()));

        TpuLog saved = repository.save(entity);  // 저장과 동시에 ID 획득

        // 저장된 Entity → DTO 변환
        TpuLogDto savedDto = new TpuLogDto();
        savedDto.setId(saved.getId());
        savedDto.setAuthor(saved.getAuthor());
        savedDto.setDate(saved.getDate().toString());
        savedDto.setProduction_quantity(saved.getProduction_quantity());
        savedDto.setValve_defect(saved.getValve_defect());
        savedDto.setWelding_defect(saved.getWelding_defect());
        savedDto.setInspection_defect(saved.getInspection_defect());
        savedDto.setDefective_quantity(saved.getDefective_quantity());
        savedDto.setCompletion_quantity(saved.getCompletion_quantity());
        return savedDto;
    }

    public List<TpuLogDto> getAllLogs() {
        return repository.findAll().stream().map(entity -> {
            TpuLogDto dto = new TpuLogDto();
            dto.setId(entity.getId());
            dto.setAuthor(entity.getAuthor());
            dto.setDate(entity.getDate().toString());
            dto.setProduction_quantity(entity.getProduction_quantity());
            dto.setValve_defect(entity.getValve_defect());
            dto.setWelding_defect(entity.getWelding_defect());
            dto.setInspection_defect(entity.getInspection_defect());
            dto.setDefective_quantity(entity.getDefective_quantity());
            dto.setCompletion_quantity(entity.getCompletion_quantity());
            return dto;
        }).toList();
    }

    public TpuLogDto getById(Long id) {
        return repository.findById(id).map(entity -> {
            TpuLogDto dto = new TpuLogDto();
            dto.setId(entity.getId());
            dto.setAuthor(entity.getAuthor());
            dto.setDate(entity.getDate().toString());
            dto.setProduction_quantity(entity.getProduction_quantity());
            dto.setValve_defect(entity.getValve_defect());
            dto.setWelding_defect(entity.getWelding_defect());
            dto.setInspection_defect(entity.getInspection_defect());
            dto.setDefective_quantity(entity.getDefective_quantity());
            dto.setCompletion_quantity(entity.getCompletion_quantity());
            return dto;
        }).orElse(null);
    }
}