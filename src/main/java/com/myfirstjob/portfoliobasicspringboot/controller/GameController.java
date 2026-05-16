package com.myfirstjob.portfoliobasicspringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GameController {

    @GetMapping("/moguri/game")
    public String loadMain(){
        return "game";
    }
}
