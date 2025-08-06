package com.manudev.crypto.controller;

import com.manudev.crypto.model.CryptoPrice;
import com.manudev.crypto.service.CryptoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CryptoController {

    @Autowired
    private CryptoService cryptoService;

    @GetMapping("/price/{symbol}")
    public double getPrice(@PathVariable String symbol) {
        return cryptoService.updatePrice(symbol).getPriceUsd();
    }

    @GetMapping("/history/{symbol}")
    public List<CryptoPrice> getHistory(@PathVariable String symbol) {
        return cryptoService.getHistory(symbol);
    }

    @PostMapping("update/{symbol}")
    public CryptoPrice updatePrice(@PathVariable String symbol) {
        return cryptoService.updatePrice(symbol);
    }

}
