package com.elias.setta.projeto.database.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"evento_id", "participante_id"}))
@Getter
@Setter
@NoArgsConstructor
public class Inscricao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false) private Evento evento;
    @ManyToOne(optional = false) private Participante participante;
    private LocalDateTime dataInscricao = LocalDateTime.now();
}
