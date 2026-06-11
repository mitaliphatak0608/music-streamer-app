package com.example.musicstreamer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class MusicController {

    @Autowired
    private SongRepository songRepository;
    @Autowired
    private PlaylistRepository playlistRepository;
    @Autowired
    private UserRepository userRepository;


    // --- EXISTING SONG ENDPOINTS ---
    @GetMapping("/songs")
    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }

    @GetMapping("/songs/search")
    public List<Song> searchSongs(@RequestParam String query) {
        return songRepository.findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(query, query);
    }
    
    // --- EXISTING USER & PLAYLIST ENDPOINTS ---
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User newUser) {
        if (userRepository.findByUsername(newUser.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username is already taken");
        }
        if (userRepository.findByEmail(newUser.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email is already in use");
        }
        userRepository.save(newUser);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            return ResponseEntity.ok(userOpt.get());
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }

    @GetMapping("/users/{userId}/playlists")
    public ResponseEntity<List<Playlist>> getUserPlaylists(@PathVariable Integer userId) {
        if (!userRepository.existsById(userId)) {
            return ResponseEntity.notFound().build();
        }
        List<Playlist> playlists = playlistRepository.findByUser_Id(userId);
        return ResponseEntity.ok(playlists);
    }

    @PostMapping("/users/{userId}/playlists")
    public ResponseEntity<Playlist> createPlaylist(@PathVariable Integer userId, @RequestBody Map<String, String> payload) {
        String playlistName = payload.get("name");
        return userRepository.findById(userId).map(user -> {
            Playlist newPlaylist = new Playlist();
            newPlaylist.setName(playlistName);
            newPlaylist.setUser(user);
            playlistRepository.save(newPlaylist);
            return ResponseEntity.ok(newPlaylist);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/playlists/{playlistId}")
    public ResponseEntity<Void> deletePlaylist(@PathVariable Integer playlistId) {
        return playlistRepository.findById(playlistId).map(playlist -> {
            playlistRepository.delete(playlist);
            return ResponseEntity.ok().<Void>build();
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/playlists/{playlistId}/songs")
    public ResponseEntity<Playlist> addSongToPlaylist(@PathVariable Integer playlistId, @RequestBody Map<String, Integer> payload) {
        Integer songId = payload.get("songId");
        Optional<Playlist> playlistOpt = playlistRepository.findById(playlistId);
        Optional<Song> songOpt = songRepository.findById(songId);

        if (playlistOpt.isPresent() && songOpt.isPresent()) {
            Playlist playlist = playlistOpt.get();
            Song song = songOpt.get();
            playlist.getSongs().add(song);
            playlistRepository.save(playlist);
            return ResponseEntity.ok(playlist);
        }
        return ResponseEntity.notFound().build();
    }

     @DeleteMapping("/playlists/{playlistId}/songs/{songId}")
    public ResponseEntity<Playlist> removeSongFromPlaylist(@PathVariable Integer playlistId, @PathVariable Integer songId) {
        Optional<Playlist> playlistOpt = playlistRepository.findById(playlistId);
        Optional<Song> songOpt = songRepository.findById(songId);

        if (playlistOpt.isPresent() && songOpt.isPresent()) {
            Playlist playlist = playlistOpt.get();
            Song song = songOpt.get();
            playlist.getSongs().remove(song);
            playlistRepository.save(playlist);
            return ResponseEntity.ok(playlist);
        }
        return ResponseEntity.notFound().build();
    }
    
}

