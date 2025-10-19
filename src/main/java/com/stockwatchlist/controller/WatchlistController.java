package com.stockwatchlist.controller;

import com.stockwatchlist.model.Watchlist;
import com.stockwatchlist.service.WatchlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
public class WatchlistController {

    @Autowired
    private WatchlistService watchlistService;

    // POST /api/watchlist – Add stock to user's watchlist
    @PostMapping("/api/watchlist")
    @ResponseStatus(HttpStatus.CREATED)
    public Watchlist addStock(
            @RequestParam Long userId,
            @RequestParam Long stockId,
            @RequestBody Watchlist watchlistDetails)
    {
        return watchlistService.addStockToWatchlist(userId, stockId, watchlistDetails);
    }

    // GET /api/watchlist/user/{id} – View user's watchlist
    @GetMapping("/api/watchlist/user/{id}")
    public List<Watchlist> getUserWatchlist(@PathVariable("id") Long userId) {
        return watchlistService.getUserWatchlist(userId);
    }

    // PUT /api/watchlist/{id} – Update target price or notes
    @PutMapping("/api/watchlist/{id}")
    public ResponseEntity<Watchlist> updateWatchlistEntry(
            @PathVariable Long id,
            @RequestParam(required = false) BigDecimal targetPrice,
            @RequestParam(required = false) String notes) {

        Watchlist updatedEntry = watchlistService.updateWatchlistEntry(id, targetPrice, notes);

        if (updatedEntry != null) {
            return ResponseEntity.ok(updatedEntry); // Returns 200 OK
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // Returns 404 NOT FOUND
        }
    }

    // DELETE /api/watchlist/{id} – Remove stock from watchlist
    @DeleteMapping("/api/watchlist/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeStock(@PathVariable Long id) {
        watchlistService.removeStockFromWatchlist(id);
    }

    // GET /api/reports/user/{id} – Generate mock performance report
    @GetMapping("/api/reports/user/{id}")
    public String getMockReport(@PathVariable("id") Long userId) {
        return watchlistService.generateMockReport(userId);
    }
}