package com.manudev.crypto.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CoinGeckoService {

    private RestTemplate restTemplate = new RestTemplate();

    private double getPriceUSD(String symbol) {
        String id = mapSymbolToId(symbol);
        String url = 
    }
}
