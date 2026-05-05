package com.gamehok.tournament.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="tournament")
public class Tournament {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column(name="name")
    private String name;

    @Column(name="format")
    private String format;

    @Column(name="status")
    private String status;
}
