
package com.elias.setta.projeto.service;

import com.elias.setta.projeto.database.model.Evento;
import com.elias.setta.projeto.database.repository.EventoRepository;
import com.elias.setta.projeto.dto.EventoRequest;
import com.elias.setta.projeto.exception.RecursoNaoEncontradoException;
import com.elias.setta.projeto.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventoService {

    private final EventoRepository repo;

    public List<Evento> listar() {
        return repo.findAll();
    }

    public Evento buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException(
                                "Evento não encontrado: " + id
                        )
                );
    }

    public Evento criar(EventoRequest r) {

        // Verifica se a data final é anterior à data inicial
        if (r.dataFim().isBefore(r.dataInicio())) {
            throw new RegraNegocioException(
                    "Data fim deve ser após a data início"
            );
        }

        // Verifica se o evento já está cadastrado
        if (repo.existsByNomeIgnoreCaseAndLocalIgnoreCaseAndDataInicio(
                r.nome(),
                r.local(),
                r.dataInicio()
        )) {
            throw new RegraNegocioException(
                    "Já existe um evento com esse nome, local e data de início"
            );
        }

        // Cria o evento
        Evento e = new Evento();

        e.setNome(r.nome());
        e.setDescricao(r.descricao());
        e.setDataInicio(r.dataInicio());
        e.setDataFim(r.dataFim());
        e.setLocal(r.local());
        e.setCapacidade(r.capacidade());

        return repo.save(e);
    }

    public void excluir(Long id) {
        repo.delete(buscar(id));
    }
}
