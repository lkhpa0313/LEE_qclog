package com.example.qclog.controller;

import com.example.qclog.dto.QuanfoamLogDto;
import com.example.qclog.dto.TireLogDto;
import com.example.qclog.service.QuanfoamLogService;
import com.example.qclog.service.TireLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quanfoam")
@RequiredArgsConstructor
public class QuanfoamLogController {

    private final QuanfoamLogService service;

    @PostMapping("/save")
    public ResponseEntity<QuanfoamLogDto> save(@RequestBody QuanfoamLogDto dto) {
        QuanfoamLogDto savedDto = service.save(dto);
        return ResponseEntity.ok(savedDto);
    }

    @PostMapping("/save-multiple")
    public ResponseEntity<String> saveMultiple(@RequestBody List<QuanfoamLogDto> dtoList) {
        for (QuanfoamLogDto dto : dtoList) {
            service.save(dto);
        }
        return ResponseEntity.ok("타이어 데이터 저장 완료");
    }

    @GetMapping("/list")
    public ResponseEntity<List<QuanfoamLogDto>> getAllLogs() {
        List<QuanfoamLogDto> list = service.getAllLogs();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuanfoamLogDto> getById(@PathVariable Long id) {
        QuanfoamLogDto dto = service.getById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}