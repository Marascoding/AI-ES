package com.puzzle.game.controller;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/v1/puzzle")
public class GameController {

    @GetMapping("/bfs")
    public String bfs() {
        return "{\"message\":\"BFS algorithm executed successfully\"}";
    }

    @GetMapping("/csrf")
    public CsrfToken getCsrfToken(CsrfToken token) {
        return token;
    }

}
