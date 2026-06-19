package com.aptitudehub.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class FrontendController {

    @GetMapping(value = {"/", "/index.html", "/problems", "/concepts", "/profile"})
    public String index() {
        return "index";
    }
}
