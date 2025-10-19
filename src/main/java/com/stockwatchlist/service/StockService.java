package com.stockwatchlist.service;

import com.stockwatchlist.model.Stock;
import com.stockwatchlist.repository.StockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.math.BigDecimal;
import java.math.RoundingMode; // Required for precise decimal rounding

@Service
public class StockService {

    @Autowired
    private StockRepository stockRepository;

    public Stock addNewStock(Stock stock) {
        return stockRepository.save(stock);
    }

    public List<Stock> findAllStocks() {
        return stockRepository.findAll();
    }

    // REQUIRED METHOD: Finds a Stock by its ID (for use by other services)
    public Stock findStockById(Long stockId) {
        return stockRepository.findById(stockId).orElse(null);
    }

    // NEW REQUIRED METHOD: Finds a Stock by its ticker symbol
    public Optional<Stock> findStockBySymbol(String symbol) {
        // This relies on you defining the findBySymbol method in StockRepository
        return stockRepository.findBySymbol(symbol);
    }

    // Updates the currentPrice of an existing Stock
    public Stock updatePrice(Long stockId, BigDecimal newPrice) {
        Optional<Stock> stockOptional = stockRepository.findById(stockId);

        if (stockOptional.isPresent()) {
            Stock existingStock = stockOptional.get();

            // Update the price field
            existingStock.setCurrentPrice(newPrice);

            // Save the updated stock back to the database
            return stockRepository.save(existingStock);
        } else {
            // Stock not found
            return null;
        }
    }

    // ====================================================================
    // NEW METHOD: Finds or Creates Stock (to allow unknown symbols)
    // ====================================================================

    /**
     * Finds a stock by symbol or creates a new one with mock data if it doesn't exist.
     * This simulates fetching new stock data from an external API.
     */
    public Stock findOrCreateStock(String symbol) {
        String upperSymbol = symbol.toUpperCase();
        Optional<Stock> stockOptional = stockRepository.findBySymbol(upperSymbol);

        if (stockOptional.isPresent()) {
            return stockOptional.get();
        } else {
            // --- MOCK DATA CREATION ---
            Stock newStock = new Stock();
            newStock.setSymbol(upperSymbol);

            // Use a generic name for simulation
            newStock.setName("Simulated Stock (" + upperSymbol + ")");

            // Generate a mock price (e.g., between 10.00 and 200.00)
            double mockPrice = 10.00 + (Math.random() * 190.00);

            // Set and round the price to 2 decimal places
            newStock.setCurrentPrice(BigDecimal.valueOf(mockPrice).setScale(2, RoundingMode.HALF_UP));

            // Save the newly created Stock entity
            return stockRepository.save(newStock);
        }
    }
}