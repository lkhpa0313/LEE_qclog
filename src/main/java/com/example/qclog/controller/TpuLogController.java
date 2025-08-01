package com.example.qclog.controller;

import com.example.qclog.dto.TpuLogDto;
import com.example.qclog.service.TpuLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tpu")
@RequiredArgsConstructor
public class TpuLogController {

    private final TpuLogService service;

    @PostMapping("/save")
    public ResponseEntity<TpuLogDto> save(@RequestBody TpuLogDto dto) {
        TpuLogDto savedDto = service.save(dto);
        return ResponseEntity.ok(savedDto);
    }

    @PostMapping("/save-multiple")
    public ResponseEntity<String> saveMultiple(@RequestBody List<TpuLogDto> dtoList) {
        for (TpuLogDto dto : dtoList) {
            service.save(dto);
        }
        return ResponseEntity.ok("타이어 데이터 저장 완료");
    }

    @GetMapping("/list")
    public ResponseEntity<List<TpuLogDto>> getAllLogs() {
        List<TpuLogDto> list = service.getAllLogs();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TpuLogDto> getById(@PathVariable Long id) {
        TpuLogDto dto = service.getById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}