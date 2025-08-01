package com.example.qclog.controller;

import com.example.qclog.dto.TireLogDto;
import com.example.qclog.dto.TubelessLogDto;
import com.example.qclog.service.TireLogService;
import com.example.qclog.service.TubelessLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tubeless")
@RequiredArgsConstructor
public class TubelessLogController {

    private final TubelessLogService service;

    @PostMapping("/save")
    public ResponseEntity<TubelessLogDto> save(@RequestBody TubelessLogDto dto) {
        TubelessLogDto savedDto = service.save(dto);
        return ResponseEntity.ok(savedDto);
    }

    @PostMapping("/save-multiple")
    public ResponseEntity<String> saveMultiple(@RequestBody List<TubelessLogDto> dtoList) {
        for (TubelessLogDto dto : dtoList) {
            service.save(dto);
        }
        return ResponseEntity.ok("타이어 데이터 저장 완료");
    }

    @GetMapping("/list")
    public ResponseEntity<List<TubelessLogDto>> getAllLogs() {
        List<TubelessLogDto> list = service.getAllLogs();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TubelessLogDto> getById(@PathVariable Long id) {
        TubelessLogDto dto = service.getById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
