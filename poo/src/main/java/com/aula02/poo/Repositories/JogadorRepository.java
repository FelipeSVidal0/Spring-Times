package com.aula02.poo.Repositories;

import com.aula02.poo.Model.Jogador;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;

@Registered
public interface JogadorRepository extends JpaRepository<Jogador, Long> {
}
