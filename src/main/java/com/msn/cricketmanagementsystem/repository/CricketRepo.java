package com.msn.cricketmanagementsystem.repository;

import com.msn.cricketmanagementsystem.entity.CricketEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CricketRepo extends JpaRepository<CricketEntity,Long > {
}
