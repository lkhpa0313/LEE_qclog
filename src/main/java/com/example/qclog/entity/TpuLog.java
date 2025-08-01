package com.example.qclog.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "tire_log")
public class TpuLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String production_quantity;
    private String valve_defect;
    private String welding_defect;
    private String inspection_defect;
    private String defective_quantity;
    private String completion_quantity;
    private String author;
    private LocalDate date;
}
