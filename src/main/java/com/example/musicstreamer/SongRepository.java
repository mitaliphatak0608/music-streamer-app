package com.example.musicstreamer;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SongRepository extends JpaRepository<Song, Integer> {
    // This is the new method that allows searching.
    // It finds songs where the title OR the artist contains the search term (ignoring case).
    List<Song> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(String title, String artist);
}
