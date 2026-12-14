package com.elias.setta.projeto.dto;


import jakarta.validation.constraints.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;


import java.time.LocalDateTime;

public record EventoRequest(
        @NotBlank(message = "Nome é obrigatório") String nome,
        String descricao,
        @NotNull(message = "Data início é obrigatória") @FutureOrPresent LocalDateTime dataInicio,
        @NotNull(message = "Data fim é obrigatória") LocalDateTime dataFim,
        @NotBlank(message = "Local é obrigatório") String local,
        @NotNull @Positive(message = "Capacidade deve ser maior que zero") Integer capacidade
) {}
