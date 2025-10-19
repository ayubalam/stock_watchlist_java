package com.stockwatchlist.repository;

import com.stockwatchlist.model.Watchlist;
import org.springframework.data.jpa.repository.JpaRepository; // Required Import
import org.springframework.stereotype.Repository; // Required Import
import java.util.List; // Required Import

@Repository
public interface WatchlistRepository extends JpaRepository<Watchlist, Long> {

    // Custom method to find watchlist entries by User ID (used in WatchlistService)
    List<Watchlist> findByUserUserId(Long userId);
}