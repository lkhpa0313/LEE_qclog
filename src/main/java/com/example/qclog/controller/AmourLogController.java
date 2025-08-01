package com.example.qclog.controller;

import com.example.qclog.dto.AmourLogDto;
import com.example.qclog.dto.TireLogDto;
import com.example.qclog.service.AmourLogService;
import com.example.qclog.service.TireLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/amour")
@RequiredArgsConstructor
public class AmourLogController {

    private final AmourLogService service;

    @PostMapping("/save-multiple")
    public ResponseEntity<String> saveMultiple(@RequestBody List<AmourLogDto> dtoList) {
        for (AmourLogDto dto : dtoList) {
            service.save(dto);
        }
        return ResponseEntity.ok("아머 데이터 저장 완료");
    }

    @GetMapping("/list")
    public ResponseEntity<List<AmourLogDto>> getAllLogs() {
        List<AmourLogDto> list = service.getAllLogs();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AmourLogDto> getById(@PathVariable Long id) {
        AmourLogDto dto = service.getById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
