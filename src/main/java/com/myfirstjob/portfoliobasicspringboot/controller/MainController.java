package com.myfirstjob.portfoliobasicspringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/main")
    public String loadMain(){
        return "main";
    }

    @GetMapping("/")
    public String redirectMain(){
        return "redirect:main";
    }
}
