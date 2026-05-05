package com.gamehok.tournament.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="match")
public class Match {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column(name="tournament_id")
    private Long tournamentId;

    @Column(name="round")
    private int round;

    @Column(name="team1_id")
    private Long team1Id;

    @Column(name="team2_id")
    private Long team2Id;

    @Column(name="winner_id")
    private Long winnerId;

    @Column(name="status")
    private String status;
}
