package com.gamehok.tournament.controller;

import com.gamehok.tournament.entity.Match;
import com.gamehok.tournament.entity.Tournament;
import com.gamehok.tournament.service.TournamentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tournaments")
@RequiredArgsConstructor
public class TournamentController {

    private final TournamentService tournamentService;


    // creating new Tournament
    @PostMapping
    public Tournament create(@RequestParam String name, @RequestParam String format) {
        return tournamentService.createTournament(name, format);
    }


    //fetch all tournament
    @PostMapping("/{id}/bracket")
    public List<Match> generate(@PathVariable Long id, @RequestBody List<Long> teamIds) {
        return tournamentService.generateBracket(id, teamIds);
    }
}