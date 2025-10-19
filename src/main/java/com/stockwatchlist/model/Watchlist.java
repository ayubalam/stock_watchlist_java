package com.stockwatchlist.model;

import lombok.Data;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // REQUIRED IMPORT

@Entity
@Table(name = "watchlist")
@Data
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"}) // CRITICAL FIX: Ignores Hibernate proxy fields during JSON serialization
public class Watchlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long watchlistId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stock_id", nullable = false)
    private Stock stock;

    @Column(name = "target_price", precision = 10, scale = 2)
    private BigDecimal targetPrice;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "added_date", nullable = false)
    private LocalDateTime addedDate;
}