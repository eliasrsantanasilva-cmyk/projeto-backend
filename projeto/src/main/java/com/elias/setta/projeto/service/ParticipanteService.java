package com.elias.setta.projeto.service;

import com.elias.setta.projeto.database.model.Participante;
import com.elias.setta.projeto.database.repository.ParticipanteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ParticipanteService {

    private final ParticipanteRepository repository;

    public Participante criar(Participante participante) {

        if (repository.existsByEmail(participante.getEmail())) {
            throw new RuntimeException("Email já cadastrado!");
        }

        return repository.save(participante);
    }
}