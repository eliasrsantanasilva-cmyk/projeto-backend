package com.elias.setta.projeto.dto;

import com.elias.setta.projeto.database.model.Evento;
import java.time.LocalDateTime;

public record EventoResponse(
        Long id,
        String nome,
        String descricao,
        LocalDateTime dataInicio,
        LocalDateTime dataFim,
        String local,
        Integer capacidade
) {
    public static EventoResponse from(Evento e) {
        return new EventoResponse(e.getId(), e.getNome(), e.getDescricao(),
                e.getDataInicio(), e.getDataFim(), e.getLocal(), e.getCapacidade());
    }
}
