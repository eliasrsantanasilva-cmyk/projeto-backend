package com.elias.setta.projeto.service;

import com.elias.setta.projeto.database.model.Evento;
import com.elias.setta.projeto.database.model.Inscricao;
import com.elias.setta.projeto.database.model.Participante;
import com.elias.setta.projeto.database.repository.InscricaoRepository;
import com.elias.setta.projeto.database.repository.ParticipanteRepository;
import com.elias.setta.projeto.exception.RecursoNaoEncontradoException;
import com.elias.setta.projeto.exception.RegraNegocioException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InscricaoService {

    private final InscricaoRepository inscricaoRepo;
    private final EventoService eventoService;
    private final ParticipanteRepository participanteRepo;

    @Transactional
    public Inscricao inscrever(Long eventoId, Long participanteId) {

        Evento evento = eventoService.buscar(eventoId);

        Participante p = participanteRepo.findById(participanteId)
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException("Participante não encontrado"));

        // Verifica se o participante já está inscrito no evento
        if (inscricaoRepo.existsByEvento_IdAndParticipante_Id(eventoId, participanteId)) {
            throw new RegraNegocioException("Participante já está inscrito neste evento");
        }

        // Verifica se o evento atingiu sua capacidade
        if (inscricaoRepo.countByEventoId(eventoId) >= evento.getCapacidade()) {
            throw new RegraNegocioException("Evento lotado");
        }

        Inscricao i = new Inscricao();
        i.setEvento(evento);
        i.setParticipante(p);

        return inscricaoRepo.save(i);
    }
}