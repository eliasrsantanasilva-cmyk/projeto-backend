package com.elias.setta.projeto.database.repository;

import com.elias.setta.projeto.database.model.Evento;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {
    List<Evento> findByNomeContainingIgnoreCase(String nome);

    boolean existsByNomeIgnoreCaseAndLocalIgnoreCaseAndDataInicio(@NotBlank(message = "Nome é obrigatório") String nome, @NotBlank(message = "Local é obrigatório") String local, @NotNull(message = "Data início é obrigatória") @FutureOrPresent LocalDateTime localDateTime);
}