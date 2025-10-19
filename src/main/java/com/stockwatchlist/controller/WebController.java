package com.stockwatchlist.controller;

import com.stockwatchlist.model.Watchlist;
import com.stockwatchlist.model.Stock;
import com.stockwatchlist.model.User; // <-- REQUIRED IMPORT
import com.stockwatchlist.service.WatchlistService;
import com.stockwatchlist.service.StockService;
import com.stockwatchlist.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime; // <-- REQUIRED IMPORT
import java.util.Optional;

@Controller
public class WebController {

    @Autowired
    private WatchlistService watchlistService;

    @Autowired
    private StockService stockService;

    @Autowired
    private UserService userService;

    // Maps to http://localhost:8083/ (The Consolidated Dashboard)
    @GetMapping("/")
    public String index(Model model) {
        Long userId = 1L;
        model.addAttribute("watchlistEntries", watchlistService.getUserWatchlist(userId));
        model.addAttribute("users", userService.findAllUsers());

        // 1. Objects for Stock Form
        model.addAttribute("watchlistEntry", new Watchlist());
        model.addAttribute("stockSymbol", "");

        // 2. Object for User Registration Form <-- ADD THIS
        model.addAttribute("newUser", new User());

        if (model.getAttribute("error") == null && model.containsAttribute("errorMessage")) {
            model.addAttribute("error", model.getAttribute("errorMessage"));
        }

        return "index";
    }

    // Handles the DELETE request (Redirects to the dashboard)
    @GetMapping("/watchlist/delete/{id}")
    public String deleteWatchlistEntry(@PathVariable Long id) {
        watchlistService.removeStockFromWatchlist(id);
        return "redirect:/";
    }

    // Process Add Stock Form (POST)
    @PostMapping("/watchlist")
    public String addStockToWatchlist(@ModelAttribute("watchlistEntry") Watchlist watchlistEntry,
                                      @RequestParam("stockSymbol") String stockSymbol,
                                      Model model) {
        Long userId = 1L;
        Stock stock = stockService.findOrCreateStock(stockSymbol.toUpperCase());
        Long stockId = stock.getStockId();

        watchlistService.addStockToWatchlist(userId, stockId, watchlistEntry);

        return "redirect:/";
    }

    // NEW: Process User Registration Form (POST) <-- ADD THIS ENTIRE METHOD
    @PostMapping("/users/register")
    public String registerUser(@ModelAttribute("newUser") User newUser) {

        // Note: The registerUser service method is responsible for setting the joinDate and saving.
        userService.registerUser(newUser);

        return "redirect:/"; // Redirects to the dashboard, which refreshes the user list
    }
}