package com.manudev.crypto.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class CoinGeckoService {

    private RestTemplate restTemplate = new RestTemplate();

    public double getPriceUsd(String symbol) {
        String id = mapSymbolToId(symbol);
        String url = "https://api.coingecko.com/api/v3/simple/price?ids=" + id + "&vs_currencies=usd";

        Map<String, Map<String,Double>> response = restTemplate.getForObject(url, Map.class);
        return response.get(id).get("usd");
    }

    private String mapSymbolToId(String symbol) {
        return switch (symbol.toUpperCase()) {
            case "BTC" -> "bitcoin";
            case "ETH" -> "ethereum";
            default -> throw new RuntimeException("Moneda no soportada");
        };
    }
}
