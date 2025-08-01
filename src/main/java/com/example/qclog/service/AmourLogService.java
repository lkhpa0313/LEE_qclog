package com.example.qclog.service;

import com.example.qclog.dto.AmourLogDto;
import com.example.qclog.entity.AmourLog;
import com.example.qclog.repository.AmourLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AmourLogService {

    private final AmourLogRepository repository;

    public AmourLogDto save(AmourLogDto dto) {
        AmourLog entity = new AmourLog();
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

        AmourLog saved = repository.save(entity);

        AmourLogDto savedDto = new AmourLogDto();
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

    public List<AmourLogDto> getAllLogs() {
        return repository.findAll().stream().map(entity -> {
            AmourLogDto dto = new AmourLogDto();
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

    public AmourLogDto getById(Long id) {
        return repository.findById(id).map(entity -> {
            AmourLogDto dto = new AmourLogDto();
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
