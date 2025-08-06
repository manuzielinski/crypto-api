package com.manudev.crypto.repository;

import com.manudev.crypto.model.CryptoPrice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CryptoPriceRepository extends JpaRepository<CryptoPrice, Long> {

    List<CryptoPrice> findBySymbolOrderByTimestampDesc(String symbol);
}
