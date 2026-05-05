package com.gamehok.tournament.repository;

import com.gamehok.tournament.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TeamRepository extends JpaRepository<Team, Long> {
    List<Team> findByIdIn(List<Long> ids);
}
