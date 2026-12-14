package com.elias.setta.projeto.controller;

import com.elias.setta.projeto.database.model.Participante;
import com.elias.setta.projeto.service.ParticipanteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/participantes")
@RequiredArgsConstructor
public class ParticipanteController {

    private final ParticipanteService service;

    @PostMapping
    public ResponseEntity<Participante> criar(@RequestBody Participante participante) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(participante));
    }
}