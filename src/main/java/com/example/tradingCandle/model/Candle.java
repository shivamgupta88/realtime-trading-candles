package com.example.tradingCandle.model;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Candle implements Serializable {

    private double open ; 
    private double close ; 
    private double high ; 
    private double low ; 
    private long timestamp ; 
    
}
