package com.example.qclog.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "qc_log")
@Data
public class QcLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private LocalDate date;

    private String machine;
    private String product;
    private String injectTemp;
    private String moldTemp;
    private String curingtime;
    private String strength;
    private String elongation;
    private String modulus;


    @Column(name = "main_data_json", columnDefinition = "LONGTEXT")
    private String mainDataJson;
}



