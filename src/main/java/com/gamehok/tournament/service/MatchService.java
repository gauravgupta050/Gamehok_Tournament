package com.gamehok.tournament.service;

import com.gamehok.tournament.entity.Match;
import com.gamehok.tournament.repository.MatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final MatchRepository matchRepository;



    public Match submitResult(Long matchId, Long winnerId) {
        Match match = matchRepository.findById(matchId).orElseThrow();
        match.setWinnerId(winnerId);
        match.setStatus("COMPLETED");
        return matchRepository.save(match);
    }
}
