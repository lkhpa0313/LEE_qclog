package com.example.qclog.dto;

import lombok.Data;

@Data
public class TubelessLogDto {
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
    private String date;
}