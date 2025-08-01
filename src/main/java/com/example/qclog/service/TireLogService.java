package com.example.qclog.service;

import com.example.qclog.dto.TireLogDto;
import com.example.qclog.entity.TireLog;
import com.example.qclog.repository.TireLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TireLogService {

    private final TireLogRepository repository;

    public TireLogDto save(TireLogDto dto) {
        TireLog entity = new TireLog();
        entity.setMachine(dto.getMachine());
        entity.setProduct(dto.getProduct());
        entity.setInjectTemp(dto.getInjectTemp());
        entity.setMoldTemp(dto.getMoldTemp());
        entity.setCuringtime(dto.getCuringtime());
        entity.setStrength(dto.getStrength());
        entity.setElongation(dto.getElongation());
        entity.setModulus(dto.getModulus());
        entity.setAuthor(dto.getAuthor());
        entity.setDate(LocalDate.parse(dto.getDate()));

        TireLog saved = repository.save(entity);  // 저장과 동시에 ID 획득

        // 저장된 Entity → DTO 변환
        TireLogDto savedDto = new TireLogDto();
        savedDto.setId(saved.getId());
        savedDto.setAuthor(saved.getAuthor());
        savedDto.setDate(saved.getDate().toString());
        savedDto.setMachine(saved.getMachine());
        savedDto.setProduct(saved.getProduct());
        savedDto.setInjectTemp(saved.getInjectTemp());
        savedDto.setMoldTemp(saved.getMoldTemp());
        savedDto.setCuringtime(saved.getCuringtime());
        savedDto.setStrength(saved.getStrength());
        savedDto.setElongation(saved.getElongation());
        savedDto.setModulus(saved.getModulus());
        return savedDto;
    }

    public List<TireLogDto> getAllLogs() {
        return repository.findAll().stream().map(entity -> {
            TireLogDto dto = new TireLogDto();
            dto.setId(entity.getId());
            dto.setAuthor(entity.getAuthor());
            dto.setDate(entity.getDate().toString());
            dto.setMachine(entity.getMachine());
            dto.setProduct(entity.getProduct());
            dto.setInjectTemp(entity.getInjectTemp());
            dto.setMoldTemp(entity.getMoldTemp());
            dto.setCuringtime(entity.getCuringtime());
            dto.setStrength(entity.getStrength());
            dto.setElongation(entity.getElongation());
            dto.setModulus(entity.getModulus());
            return dto;
        }).toList();
    }

    public TireLogDto getById(Long id) {
        return repository.findById(id).map(entity -> {
            TireLogDto dto = new TireLogDto();
            dto.setId(entity.getId());
            dto.setAuthor(entity.getAuthor());
            dto.setDate(entity.getDate().toString());
            dto.setMachine(entity.getMachine());
            dto.setProduct(entity.getProduct());
            dto.setInjectTemp(entity.getInjectTemp());
            dto.setMoldTemp(entity.getMoldTemp());
            dto.setCuringtime(entity.getCuringtime());
            dto.setStrength(entity.getStrength());
            dto.setElongation(entity.getElongation());
            dto.setModulus(entity.getModulus());
            return dto;
        }).orElse(null);
    }
}

