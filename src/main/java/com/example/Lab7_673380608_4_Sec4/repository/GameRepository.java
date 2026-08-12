package com.example.Lab7_673380608_4_Sec4.repository;

import com.example.Lab7_673380608_4_Sec4.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
}