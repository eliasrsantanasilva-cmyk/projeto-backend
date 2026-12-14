package com.elias.setta.projeto.controller;

import com.elias.setta.projeto.database.model.Evento;
import com.elias.setta.projeto.database.model.Inscricao;
import com.elias.setta.projeto.dto.EventoRequest;
import com.elias.setta.projeto.service.EventoService;
import com.elias.setta.projeto.service.InscricaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/eventos")
@RequiredArgsConstructor
public class EventoController {
    private final EventoService service;
    private final InscricaoService inscricaoService;

    @GetMapping
    public List<Evento> listar() {
        return service.listar(); }

    @GetMapping("/{id}")
    public Evento buscar(@PathVariable Long id) {
        return service.buscar(id); }

    @PostMapping
    public ResponseEntity<Evento> criar(@RequestBody @Valid EventoRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(req));
    }

    @PostMapping("/{id}/inscricoes/{participanteId}")
    public ResponseEntity<Inscricao> inscrever(@PathVariable Long id, @PathVariable Long participanteId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inscricaoService.inscrever(id, participanteId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> excluir(@PathVariable Long id) {
        service.excluir(id);

        return ResponseEntity.ok(
                Map.of("mensagem", "Evento excluído com sucesso!")
        );
    }
}
