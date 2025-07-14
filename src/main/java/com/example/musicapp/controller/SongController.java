package com.example.musicapp.controller;

import com.example.musicapp.model.Song;
import com.example.musicapp.model.repository.SongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SongController {

    @Autowired
    private SongRepository songRepository;

    // ✅ Show form (GET)
    @GetMapping("/admin/add-song")
    public String showAddSongForm(Model model) {
        model.addAttribute("song", new Song());
        return "add-song";
    }
    @GetMapping("/music")
    public String showMusicPage(@RequestParam(required = false) String keyword, Model model) {
        java.util.List<Song> songs;

        if (keyword != null && !keyword.isEmpty()) {
            songs = songRepository.findByTitleContainingIgnoreCase(keyword);
        } else {
            songs = songRepository.findAll();
        }

        model.addAttribute("songs", songs);
        model.addAttribute("keyword", keyword);
        return "music"; // must match music.html in /templates
    }
    @PostMapping("/admin/add-song")
    public String saveSong(@ModelAttribute Song song) {
        songRepository.save(song);
        return "redirect:/music";  // Redirect to the main music page after saving
    }


}
