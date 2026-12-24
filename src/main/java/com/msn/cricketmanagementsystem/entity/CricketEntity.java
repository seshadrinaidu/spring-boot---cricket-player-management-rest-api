package com.msn.cricketmanagementsystem.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="cricketPLayers")
@Setter
@Getter
public class CricketEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long playerId;
    private String cricketerName;
    private int jerseyNumber;
    private String cricketerRole;
    private int cricketerAge;
    private String countryName;
    private int matchesPlayed;
    private double strikeRate;
    private String iplTeam;

}
