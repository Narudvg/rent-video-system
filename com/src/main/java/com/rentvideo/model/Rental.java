package com.rentvideo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Rental {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Video video;

    private boolean active = true; // True = Rented, False = Returned
}