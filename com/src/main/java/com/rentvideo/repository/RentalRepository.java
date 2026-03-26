package com.rentvideo.repository;

import com.rentvideo.model.Rental;
import com.rentvideo.model.User;
import com.rentvideo.model.Video;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RentalRepository extends JpaRepository<Rental, Long> {
    // This is the magic query for the "2 video limit"
    long countByUserAndActiveTrue(User user);

    Optional<Rental> findByVideoAndUserAndActiveTrue(Video video, User user);
}