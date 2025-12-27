package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stock-entry")
public class StockEntryController {
    
    @PostMapping
    public String addStock(){
        return "Stock entry Added";
    }
}
