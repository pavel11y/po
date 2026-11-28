package org.example.pc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AccessDeniedPageController {

    @RequestMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}