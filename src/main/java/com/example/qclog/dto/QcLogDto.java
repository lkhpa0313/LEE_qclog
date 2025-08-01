package com.example.qclog.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class QcLogDto {
    private String title;
    private String author;
    private String date;

    private String machine;
    private String product;
    private String injectTemp;
    private String moldTemp;
    private String curingtime;
    private String strength;
    private String elongation;
    private String modulus;
}


