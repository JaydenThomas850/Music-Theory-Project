package com.example.Music_Project;

import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class MusicController {

    @GetMapping("/getScale")
    public ScaleBuilder scale(@RequestParam String rootNote, @RequestParam boolean major){
        ScaleBuilder scale = new ScaleBuilder(rootNote, major);
        return scale;
    }

    @GetMapping("/question")
    public Question getQuestion(@RequestParam String root, @RequestParam Boolean major){
        Question question = new Question(root, major);
        return question;
    }

    @GetMapping("/getScaleNotes")
    public String scaleNotes(@RequestParam String rootNote, @RequestParam boolean major){
        String scaleNotes = new ScaleBuilder(rootNote, major).toString();
        return scaleNotes;
    }



}
