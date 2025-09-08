package com.example.apitarefas.controller;

import com.example.apitarefas.model.Tarefa;
import com.example.apitarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Controller REST para gerenciamento de tarefas
 * Desenvolvido por: THALLES DANIEL DE CARVALHO SOARES - RU: 4711386
 */
@RestController
@RequestMapping("/api/tarefas")
@CrossOrigin(origins = "*")
public class TarefaController {
    
    @Autowired
    private TarefaRepository tarefaRepository;
    
    /**
     * Criar uma nova tarefa
     * POST /api/tarefas
     */
    @PostMapping
    public ResponseEntity<Tarefa> criarTarefa(@RequestBody Tarefa tarefa) {
        try {
            Tarefa novaTarefa = tarefaRepository.save(tarefa);
            return new ResponseEntity<>(novaTarefa, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * Consultar todas as tarefas
     * GET /api/tarefas
     */
    @GetMapping
    public ResponseEntity<List<Tarefa>> listarTodasTarefas() {
        try {
            List<Tarefa> tarefas = tarefaRepository.findAll();
            if (tarefas.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(tarefas, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * Consultar uma tarefa específica pelo ID
     * GET /api/tarefas/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarTarefaPorId(@PathVariable("id") long id) {
        Optional<Tarefa> tarefaData = tarefaRepository.findById(id);
        
        if (tarefaData.isPresent()) {
            return new ResponseEntity<>(tarefaData.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    /**
     * Atualizar uma tarefa existente
     * PUT /api/tarefas/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable("id") long id, @RequestBody Tarefa tarefa) {
        Optional<Tarefa> tarefaData = tarefaRepository.findById(id);
        
        if (tarefaData.isPresent()) {
            Tarefa tarefaExistente = tarefaData.get();
            tarefaExistente.setNome(tarefa.getNome());
            tarefaExistente.setDataEntrega(tarefa.getDataEntrega());
            tarefaExistente.setResponsavel(tarefa.getResponsavel());
            
            Tarefa tarefaAtualizada = tarefaRepository.save(tarefaExistente);
            return new ResponseEntity<>(tarefaAtualizada, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    /**
     * Remover uma tarefa
     * DELETE /api/tarefas/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deletarTarefa(@PathVariable("id") long id) {
        try {
            tarefaRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * Endpoint para criar uma tarefa de exemplo com dados do aluno
     * POST /api/tarefas/exemplo
     */
    @PostMapping("/exemplo")
    public ResponseEntity<Tarefa> criarTarefaExemplo() {
        try {
            Tarefa tarefaExemplo = new Tarefa();
            tarefaExemplo.setNome("Trabalho de Desenvolvimento Web Back-end - THALLES DANIEL DE CARVALHO SOARES");
            tarefaExemplo.setDataEntrega(LocalDate.now().plusDays(7));
            tarefaExemplo.setResponsavel("THALLES DANIEL DE CARVALHO SOARES - RU: 4711386");
            
            Tarefa novaTarefa = tarefaRepository.save(tarefaExemplo);
            return new ResponseEntity<>(novaTarefa, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * Endpoint para criar uma tarefa de exemplo via GET (para teste no navegador)
     * GET /api/tarefas/exemplo
     */
    @GetMapping("/exemplo")
    public ResponseEntity<Tarefa> criarTarefaExemploGet() {
        try {
            Tarefa tarefaExemplo = new Tarefa();
            tarefaExemplo.setNome("Trabalho de Desenvolvimento Web Back-end - THALLES DANIEL DE CARVALHO SOARES");
            tarefaExemplo.setDataEntrega(LocalDate.now().plusDays(7));
            tarefaExemplo.setResponsavel("THALLES DANIEL DE CARVALHO SOARES - RU: 4711386");
            
            Tarefa novaTarefa = tarefaRepository.save(tarefaExemplo);
            return new ResponseEntity<>(novaTarefa, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
