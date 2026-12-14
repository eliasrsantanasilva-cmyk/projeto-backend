package com.elias.setta.projeto.dto;

import com.elias.setta.projeto.database.model.Participante;

public record ParticipanteResponse(Long id, String nome, String email) {
    public static ParticipanteResponse from(Participante p) {
        return new ParticipanteResponse(p.getId(), p.getNome(), p.getEmail());
    }
}
