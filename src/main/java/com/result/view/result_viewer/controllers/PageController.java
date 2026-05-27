package com.result.view.result_viewer.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageController {

    @RequestMapping("/")
    public String index() {
        return "index";
    }

    @RequestMapping("/view_result")
    public String viewResult() {
        return "view_result";
    }
    @RequestMapping("/help")
    public String help() {
        return "help";
    }
}
