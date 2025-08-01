package com.example.qclog.controller;

import com.example.qclog.dto.OofosLogDto;
import com.example.qclog.dto.TireLogDto;
import com.example.qclog.service.OofosLogService;
import com.example.qclog.service.TireLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/oofos")
@RequiredArgsConstructor
public class OofosLogController {

    private final OofosLogService service;

    @PostMapping("/save")
    public ResponseEntity<OofosLogDto> save(@RequestBody OofosLogDto dto) {
        OofosLogDto savedDto = service.save(dto);
        return ResponseEntity.ok(savedDto);
    }

    @PostMapping("/save-multiple")
    public ResponseEntity<String> saveMultiple(@RequestBody List<OofosLogDto> dtoList) {
        for (OofosLogDto dto : dtoList) {
            service.save(dto);
        }
        return ResponseEntity.ok("우포스 데이터 저장 완료");
    }

    @GetMapping("/list")
    public ResponseEntity<List<OofosLogDto>> getAllLogs() {
        List<OofosLogDto> list = service.getAllLogs();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OofosLogDto> getById(@PathVariable Long id) {
        OofosLogDto dto = service.getById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
