package com.example.Music_Project;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MusicController {


    @GetMapping("/getScale")
    public ScaleBuilder scale(@RequestParam String rootNote, @RequestParam boolean major){
        ScaleBuilder scale = new ScaleBuilder(rootNote, major);
        return scale;
    }




}
