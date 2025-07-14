package com.example.musicapp.controller;

import com.example.musicapp.model.Song;
import com.example.musicapp.model.repository.SongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class ViewController {

    @Autowired
    private SongRepository songRepository;

    // You can add other routes here if needed (but NOT /login or /signup again)
}
