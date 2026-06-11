package com.example.musicstreamer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/playlist")
@CrossOrigin(origins = "*") // Allow your HTML frontend to access it
public class PlaylistController {

    @Autowired
    private PlaylistRepository playlistRepository;

    // Create a new playlist
    @PostMapping
    public Playlist createPlaylist(@RequestBody Playlist playlist) {
        if (playlist.getName() == null || playlist.getName().trim().isEmpty()) {
            throw new RuntimeException("Playlist name cannot be empty");
        }
        return playlistRepository.save(playlist);
    }

    // Get all playlists
    @GetMapping
    public List<Playlist> getAllPlaylists() {
        return playlistRepository.findAll();
    }
}
