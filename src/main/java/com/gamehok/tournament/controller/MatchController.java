package com.gamehok.tournament.controller;

import com.gamehok.tournament.entity.Match;
import com.gamehok.tournament.service.MatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/matches")
@RequiredArgsConstructor
public class MatchController {

    private final MatchService matchService;

    // creating new match
    @PostMapping("/{id}/result")
    public Match result(@PathVariable Long id, @RequestParam Long winnerId) {
        return matchService.submitResult(id, winnerId);
    }
}
