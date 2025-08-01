package com.example.qclog.controller;

import com.example.qclog.dto.QcLogDto;
import com.example.qclog.service.QcLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/qc")
@RequiredArgsConstructor
// ✅ 이 부분 완전히 제거하거나 정확한 origin만 지정
//@CrossOrigin(origins = "*") ❌ 삭제하세요
public class QcLogController {
    private final QcLogService service;

    @PostMapping("/save-multiple")
    public ResponseEntity<String> saveMultiple(@RequestBody List<QcLogDto> dtoList) {
        for (QcLogDto dto : dtoList) {
            service.save(dto);
        }
        return ResponseEntity.ok("일괄 저장 완료");
    }
}



