package com.stockwatchlist.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data // Provides getters, setters, constructors, etc.
@Table(name = "users") // Your table name from earlier
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(length = 50, nullable = false) // <-- CRITICAL: This is why email cannot be null
    private String name;

    @Column(unique = true, nullable = false) // <-- CRITICAL: MUST be set by JSON
    private String email;

    private String contactNo; // Assumed to be nullable if not specified in POST

    private LocalDateTime joinDate; // Handled by UserService
}