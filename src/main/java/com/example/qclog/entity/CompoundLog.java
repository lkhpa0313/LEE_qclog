package com.example.qclog.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "compound_log")
public class CompoundLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String machine;
    private String product;
    private String injectTemp;
    private String moldTemp;
    private String curingtime;
    private String strength;
    private String elongation;
    private String modulus;
    private String author;
    private LocalDate date;
}
