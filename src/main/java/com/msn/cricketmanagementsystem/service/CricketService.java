package com.msn.cricketmanagementsystem.service;

import com.msn.cricketmanagementsystem.entity.CricketEntity;

import java.util.List;

public interface CricketService {

    CricketEntity createPlayer(CricketEntity cricketEntity);
    List<CricketEntity> getAllPlayers();
    CricketEntity getPlayerById(Long playerId);
    CricketEntity updatePlayerById(CricketEntity cricketEntity, Long playerId);
    void deletePlayerById(Long playerId);
}
