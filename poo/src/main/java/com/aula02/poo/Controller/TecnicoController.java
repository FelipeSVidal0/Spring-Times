package com.aula02.poo.Controller;


import com.aula02.poo.Model.Jogador;
import com.aula02.poo.Model.Time;
import com.aula02.poo.Model.Treinador;
import com.aula02.poo.Repositories.TreinadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/treinador/{nome_time}")
public class TecnicoController {
    @Autowired
    private TreinadorRepository treinadorRepository;

    public Optional<Treinador> getAllByTime(@PathVariable Long id){
        return treinadorRepository.findById(id);
    }
}
