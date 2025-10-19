package com.stockwatchlist.controller;

import com.stockwatchlist.model.Stock;
import com.stockwatchlist.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/stocks")
public class StockController {

    @Autowired
    private StockService stockService;

    // POST /api/stocks – Add new stock
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Stock addNewStock(@RequestBody Stock stock) {
        return stockService.addNewStock(stock);
    }

    // GET /api/stocks – View all stocks
    @GetMapping
    public List<Stock> getAllStocks() {
        return stockService.findAllStocks();
    }

    // PUT /api/stocks/{id}/price – Used to mock stock price updates [cite: 80]
    @PutMapping("/{id}/price")
    public Stock updateStockPrice(@PathVariable Long id, @RequestBody BigDecimal newPrice) {
        return stockService.updatePrice(id, newPrice);
    }
}