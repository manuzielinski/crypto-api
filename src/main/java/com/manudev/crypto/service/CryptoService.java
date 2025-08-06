package com.manudev.crypto.service;

import com.manudev.crypto.model.CryptoPrice;
import com.manudev.crypto.repository.CryptoPriceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CryptoService {

    @Autowired
    private CoinGeckoService coinGeckoService;

    @Autowired
    private CryptoPriceRepository cryptoPriceRepository;

    public CryptoPrice updatePrice(String symbol) {
        double price = coinGeckoService.getPriceUsd(symbol);
        CryptoPrice cp = new CryptoPrice();
        cp.setSymbol(symbol.toUpperCase());
        cp.setPriceUsd(price);
        cp.setLocalDateTime(LocalDateTime.now());
        return cryptoPriceRepository.save(cp);
    }

    public List<CryptoPrice> getHistory(String symbol) {
        return cryptoPriceRepository.findBySymbolOrderByTimestampDesc(symbol.toUpperCase());
    }
}
