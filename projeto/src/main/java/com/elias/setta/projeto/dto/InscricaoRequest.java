package com.elias.setta.projeto.dto;

import jakarta.validation.constraints.NotNull;

public record InscricaoRequest(
        @NotNull(message = "Participante é obrigatório") Long participanteId
) {}
