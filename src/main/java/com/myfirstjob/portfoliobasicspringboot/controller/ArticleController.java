package com.myfirstjob.portfoliobasicspringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ArticleController {

    @GetMapping("/moguri/article")
    public String loadMain(){
        return "article";
    }

}
