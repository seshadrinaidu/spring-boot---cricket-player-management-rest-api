package com.msn.cricketmanagementsystem.controller;

import com.msn.cricketmanagementsystem.entity.CricketEntity;
import com.msn.cricketmanagementsystem.service.CricketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// http://localhost:8431/cricket
@RequestMapping("/cricket")
public class CricketController {
    @Autowired
    CricketService cricketService;

    // POST : http://localhost:8431/cricket
    @PostMapping
    CricketEntity createPlayer(@RequestBody CricketEntity cricketEntity){
        return cricketService.createPlayer(cricketEntity);
    }

    // GET : http://localhost:8431/cricket/getAllCricketers
    @GetMapping("/getAllCricketers")
    List<CricketEntity> getAllCricketers(){
        return cricketService.getAllPlayers();
    }


    // GET : http://localhost:8431/cricket/getById/3
    @GetMapping("/getById/{id}")
    CricketEntity getPlayerById(@PathVariable ("id") Long playerId ){
        return cricketService.getPlayerById(playerId);
    }


    // DELETE :  http://localhost:8431/cricket/deleteById/1
    @DeleteMapping("/deleteById/{id}")
    String deletePlayerById(@PathVariable("id") Long playerId){
        cricketService.deletePlayerById(  playerId);
        return "Player Deleted Successfully";
    }


    // UPDATE : http://localhost:8431/cricket/updateById/2
    @PutMapping("/updateById/{id}")
    CricketEntity updateById(@PathVariable("id") Long playerId,@RequestBody CricketEntity cricketEntity){
        return cricketService.updatePlayerById(cricketEntity,playerId);
    }
}
