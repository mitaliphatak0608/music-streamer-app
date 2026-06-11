package com.example.musicstreamer;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Column; // <-- IMPORTANT: Make sure this import is added
import lombok.Data;

@Data
@Entity
@Table(name = "songs")
public class Song {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;
    private String artist;
    private String album;

    @Column(name = "duration_in_seconds") // Explicit mapping for underscore
    private Integer durationInSeconds;

    // THIS IS THE CRUCIAL FIX:
    // This annotation explicitly tells Java that the 'audioUrl' field
    // maps to the 'audio_url' column in the database.
    @Column(name = "audio_url")
    private String audioUrl;
}

