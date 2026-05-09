package com.acadence.backend.main.controller;

import com.acadence.backend.main.service.RankingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ranking")
@CrossOrigin
public class RankingController {

    @Autowired
    private RankingService rankingService;

    @GetMapping
    public List<Map<String, Object>> getLeaderboard() {
        return rankingService.getLeaderboard();
    }
}

