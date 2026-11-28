package com.empresa.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class FrontendController {
    @GetMapping({"/", "/login", "/gabriel"})
    public String index() { return "forward:/index.html"; }
}
