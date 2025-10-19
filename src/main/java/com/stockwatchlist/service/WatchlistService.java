package com.stockwatchlist.service;

import com.stockwatchlist.model.Watchlist;
import com.stockwatchlist.model.User;
import com.stockwatchlist.model.Stock;
import com.stockwatchlist.repository.WatchlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // <-- REQUIRED IMPORT

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.time.format.DateTimeFormatter;

@Service
public class WatchlistService {

    @Autowired
    private WatchlistRepository watchlistRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private StockService stockService;

    // Existing method to get user's watchlist (READ operation - no Transactional needed)
    public List<Watchlist> getUserWatchlist(Long userId) {
        return watchlistRepository.findByUserUserId(userId);
    }

    // CORRECTED METHOD: Adds a stock to the watchlist
    @Transactional // <-- ANNOTATION ADDED: Guarantees database COMMIT
    public Watchlist addStockToWatchlist(Long userId, Long stockId, Watchlist watchlistDetails) {

        // 1. Get the User
        Optional<User> userOptional = userService.getUserById(userId);

        // 2. Get the Stock
        Stock stock = stockService.findStockById(stockId);

        if (userOptional.isPresent() && stock != null) {
            User user = userOptional.get();

            watchlistDetails.setUser(user);
            watchlistDetails.setStock(stock);
            watchlistDetails.setAddedDate(LocalDateTime.now());

            return watchlistRepository.save(watchlistDetails);
        }
        return null; // User or Stock not found
    }

    // UPDATE method
    @Transactional // <-- ANNOTATION ADDED
    public Watchlist updateWatchlistEntry(Long id, BigDecimal targetPrice, String notes) {
        Optional<Watchlist> watchlistOptional = watchlistRepository.findById(id);

        if (watchlistOptional.isPresent()) {
            Watchlist entry = watchlistOptional.get();

            // Only update fields if new values are provided
            if (targetPrice != null) {
                entry.setTargetPrice(targetPrice);
            }
            if (notes != null && !notes.trim().isEmpty()) {
                entry.setNotes(notes);
            }

            return watchlistRepository.save(entry);
        }
        return null;
    }

    // NEW METHOD 2: Remove Stock from Watchlist (DELETE operation)
    @Transactional // <-- ANNOTATION ADDED
    public void removeStockFromWatchlist(Long watchlistId) {
        // This is the simplest implementation of DELETE by ID
        watchlistRepository.deleteById(watchlistId);
    }

    // NEW METHOD 3: Generate Mock Report (READ operation - no Transactional needed)
    public String generateMockReport(Long userId) {
        List<Watchlist> watchlist = getUserWatchlist(userId);

        if (watchlist.isEmpty()) {
            return "No items in the watchlist for User ID " + userId + ".";
        }

        // Generate a simple mock report string based on the first item
        Watchlist item = watchlist.get(0);
        String date = item.getAddedDate().format(DateTimeFormatter.ISO_LOCAL_DATE);

        return String.format(
                "Mock Performance Report for User %d:\n" +
                        "Stock: %s (%s)\n" +
                        "Current Price: %.2f\n" +
                        "Target Price: %.2f\n" +
                        "Added Date: %s\n" +
                        "Note: %s\n\n" +
                        "--- This is a mock report showing basic data. ---",
                userId,
                item.getStock().getName(),
                item.getStock().getSymbol(),
                item.getStock().getCurrentPrice(),
                item.getTargetPrice(),
                date,
                item.getNotes()
        );
    }
}