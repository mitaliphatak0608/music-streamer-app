package com.example.musicstreamer;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List; // Make sure this import is here

public interface PlaylistRepository extends JpaRepository<Playlist, Integer> {
    
    // THIS IS THE NEW METHOD THAT FIXES THE ERROR
    // It tells Spring how to find all playlists that belong to a specific user ID.
    List<Playlist> findByUser_Id(Integer userId);
}