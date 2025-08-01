package com.example.qclog.controller;

import com.example.qclog.dto.CompoundLogDto;
import com.example.qclog.dto.TireLogDto;
import com.example.qclog.service.CompoundLogService;
import com.example.qclog.service.TireLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compound")
@RequiredArgsConstructor
public class CompoundLogController {

    private final CompoundLogService service;

    @PostMapping("/save")
    public ResponseEntity<CompoundLogDto> save(@RequestBody CompoundLogDto dto) {
        CompoundLogDto savedDto = service.save(dto);
        return ResponseEntity.ok(savedDto);
    }

    @PostMapping("/save-multiple")
    public ResponseEntity<String> saveMultiple(@RequestBody List<CompoundLogDto> dtoList) {
        for (CompoundLogDto dto : dtoList) {
            service.save(dto);
        }
        return ResponseEntity.ok("타이어 데이터 저장 완료");
    }

    @GetMapping("/list")
    public ResponseEntity<List<CompoundLogDto>> getAllLogs() {
        List<CompoundLogDto> list = service.getAllLogs();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompoundLogDto> getById(@PathVariable Long id) {
        CompoundLogDto dto = service.getById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
