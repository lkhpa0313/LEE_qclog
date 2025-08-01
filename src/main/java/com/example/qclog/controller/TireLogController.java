package com.example.qclog.controller;

import com.example.qclog.dto.TireLogDto;
import com.example.qclog.service.TireLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tire")
@RequiredArgsConstructor
public class TireLogController {

    private final TireLogService service;

    @PostMapping("/save")
    public ResponseEntity<TireLogDto> save(@RequestBody TireLogDto dto) {
        TireLogDto savedDto = service.save(dto);
        return ResponseEntity.ok(savedDto);
    }

    @PostMapping("/save-multiple")
    public ResponseEntity<String> saveMultiple(@RequestBody List<TireLogDto> dtoList) {
        for (TireLogDto dto : dtoList) {
            service.save(dto);
        }
        return ResponseEntity.ok("타이어 데이터 저장 완료");
    }

    @GetMapping("/list")
    public ResponseEntity<List<TireLogDto>> getAllLogs() {
        List<TireLogDto> list = service.getAllLogs();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TireLogDto> getById(@PathVariable Long id) {
        TireLogDto dto = service.getById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}


