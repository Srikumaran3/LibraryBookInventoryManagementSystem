package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stock-movement")
public class StockMovementController {
    
    @PostMapping
    public String getStockMovements(){
        return "Stock movement list";
    }
}
