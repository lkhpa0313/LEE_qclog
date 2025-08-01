package com.example.qclog.service;

import com.example.qclog.dto.CompoundLogDto;
import com.example.qclog.entity.CompoundLog;
import com.example.qclog.repository.CompoundLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CompoundLogService {

    private final CompoundLogRepository repository;

    public CompoundLogDto save(CompoundLogDto dto) {
        CompoundLog entity = new CompoundLog();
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

        CompoundLog saved = repository.save(entity);  // 저장과 동시에 ID 획득

        // 저장된 Entity → DTO 변환
        CompoundLogDto savedDto = new CompoundLogDto();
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

    public List<CompoundLogDto> getAllLogs() {
        return repository.findAll().stream().map(entity -> {
            CompoundLogDto dto = new CompoundLogDto();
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

    public CompoundLogDto getById(Long id) {
        return repository.findById(id).map(entity -> {
            CompoundLogDto dto = new CompoundLogDto();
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