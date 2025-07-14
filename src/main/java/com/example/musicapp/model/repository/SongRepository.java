package com.example.musicapp.model.repository;

import com.example.musicapp.model.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SongRepository extends JpaRepository<Song, Long> {

    // ✅ Search songs by title (case-insensitive)
    List<Song> findByTitleContainingIgnoreCase(String keyword);
}
