package com.example.musicstreamer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class MusicApplication {
    public static void main(String[] args) {
        SpringApplication.run(MusicApplication.class, args);
    }

    @Bean
    public CommandLineRunner dataLoader(SongRepository songRepository) {
        return args -> {
            if (songRepository.count() == 0) {
                Song song1 = new Song();
                song1.setTitle("Kesariya");
                song1.setArtist("Arijit Singh");
                song1.setAlbum("Brahmastra");
                song1.setDurationInSeconds(268);
                song1.setAudioUrl("https://jealous-aquamarine-xxjlwuyjum.edgeone.app/Kesariya-(SambalpuriStar.In).mp3");

                Song song2 = new Song();
                song2.setTitle("Apna Bana Le");
                song2.setArtist("Arijit Singh");
                song2.setAlbum("Bhediya");
                song2.setDurationInSeconds(261);
                song2.setAudioUrl("https://grieving-white-dtaetmdt7w.edgeone.app/Apna-Bana-Le-Mp3-Song-by-Arijit-Singh(PagalWorldi.com.co).mp3");

                Song song3 = new Song();
                song3.setTitle("Calm Down");
                song3.setArtist("Rema, Selena Gomez");
                song3.setAlbum("Rave & Roses");
                song3.setDurationInSeconds(239);
                song3.setAudioUrl("https://creepy-tan-ecp5kdohzd.edgeone.app/Calm%20Down-(Mr-Jat.in).mp3");

                Song song4 = new Song();
                song4.setTitle("Blinding Lights");
                song4.setArtist("The Weeknd");
                song4.setAlbum("After Hours");
                song4.setDurationInSeconds(200);
                song4.setAudioUrl("https://archive.org/download/BlindingLightsMp3/BlindingLights.mp3");

                Song song5 = new Song();
                song5.setTitle("As It Was");
                song5.setArtist("Harry Styles");
                song5.setAlbum("Harry's House");
                song5.setDurationInSeconds(174);
                song5.setAudioUrl("https://archive.org/download/AsItWasMp3/AsItWas.mp3");

                Song song6 = new Song();
                song6.setTitle("Levitating");
                song6.setArtist("Dua Lipa");
                song6.setAlbum("Future Nostalgia");
                song6.setDurationInSeconds(203);
                song6.setAudioUrl("https://archive.org/download/LevitatingMp3/Levitating.mp3");

                songRepository.saveAll(List.of(song1, song2, song3, song4, song5, song6));
            }
        };
    }
}

