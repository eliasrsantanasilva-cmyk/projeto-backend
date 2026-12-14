package com.elias.setta.projeto.database.repository;

import com.elias.setta.projeto.database.model.Inscricao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {
    long countByEventoId(Long eventoId);
    boolean existsByEventoIdAndParticipanteId(Long eventoId, Long participanteId);

    boolean existsByEvento_IdAndParticipante_Id(Long eventoId, Long participanteId);
}
