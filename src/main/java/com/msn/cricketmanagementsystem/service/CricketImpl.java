package com.msn.cricketmanagementsystem.service;

import com.msn.cricketmanagementsystem.entity.CricketEntity;
import com.msn.cricketmanagementsystem.repository.CricketRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CricketImpl implements CricketService{
    @Autowired
    CricketRepo cricketRepo;

    @Override
    public CricketEntity createPlayer( CricketEntity cricketEntity) {
        return cricketRepo.save(cricketEntity);
    }


    @Override
    public List<CricketEntity> getAllPlayers() {
        return cricketRepo.findAll();
    }

    @Override
    public CricketEntity getPlayerById(Long playerId) {
        return cricketRepo.findById(playerId).get();
    }

    @Override
    public CricketEntity updatePlayerById(CricketEntity cricketEntity, Long playerId) {

        CricketEntity cricketEntity1=getPlayerById(playerId);
        cricketEntity1.setCricketerName(cricketEntity.getCricketerName());
        cricketEntity1.setJerseyNumber(cricketEntity.getJerseyNumber());
        cricketEntity1.setCricketerRole(cricketEntity.getCricketerRole());
        cricketEntity1.setCricketerAge(cricketEntity.getCricketerAge());
        cricketEntity1.setCountryName(cricketEntity.getCountryName());
        cricketEntity1.setMatchesPlayed(cricketEntity.getMatchesPlayed());
        cricketEntity1.setStrikeRate(cricketEntity.getStrikeRate());
        cricketEntity1.setIplTeam(cricketEntity.getIplTeam());
        return cricketRepo.save(cricketEntity1);
    }

    @Override
    public void deletePlayerById(Long playerId) {
       cricketRepo.deleteById(playerId);
    }


}
