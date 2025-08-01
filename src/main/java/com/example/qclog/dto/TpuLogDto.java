package com.example.qclog.dto;

import lombok.Data;

@Data
public class TpuLogDto {
    private Long id;
    private String production_quantity;
    private String valve_defect;
    private String welding_defect;
    private String inspection_defect;
    private String defective_quantity;
    private String completion_quantity;
    private String author;
    private String date;
}