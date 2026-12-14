package com.elias.setta.projeto.database.repository;

import com.elias.setta.projeto.database.model.Participante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParticipanteRepository extends JpaRepository<Participante, Long> {
    boolean existsByEmail(String email);
}
