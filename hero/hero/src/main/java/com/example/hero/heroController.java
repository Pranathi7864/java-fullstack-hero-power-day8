package com.example.hero;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins ="*")
@RestController
@RequestMapping("/heroes")
public class heroController {
    private List<heroModel> heroes=new ArrayList<>();
    @GetMapping
    public List<heroModel> getHeroes()
    {
        return heroes;
    }
    @PostMapping
    public heroModel addHero(@RequestBody heroModel heromodel)
    {
        heroes.add(heromodel);
        return heromodel;
    }


}
