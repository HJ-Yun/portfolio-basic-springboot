package com.myfirstjob.portfoliobasicspringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashBoardController {

    @GetMapping("/moguri/dashboard")
    public String dashBoard(){
        return "dashboard";
    }
}
