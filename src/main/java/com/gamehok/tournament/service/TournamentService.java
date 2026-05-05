package com.gamehok.tournament.service;

import com.gamehok.tournament.entity.*;
import com.gamehok.tournament.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class TournamentService {

    private final TournamentRepository tournamentRepository;
    private final TeamRepository teamRepository;
    private final MatchRepository matchRepository;

    // new tournament
    public Tournament createTournament(String name, String format) {
        Tournament t = new Tournament();
        t.setName(name);
        t.setFormat(format);
        t.setStatus("CREATED");
        return tournamentRepository.save(t);
    }

    // making matches according to brackets
    public List<Match> generateBracket(Long tournamentId, List<Long> teamIds) {
        List<Team> teams = teamRepository.findByIdIn(teamIds);
        Collections.shuffle(teams);

        List<Match> matches = new ArrayList<>();
        for (int i = 0; i < teams.size(); i += 2) {
            Match match = new Match();
            match.setTournamentId(tournamentId);
            match.setRound(1);
            match.setTeam1Id(teams.get(i).getId());
            match.setTeam2Id(teams.get(i + 1).getId());
            match.setStatus("PENDING");
            matches.add(match);
        }
        return matchRepository.saveAll(matches);
    }
}
