package com.example.apitarefas.repository;

import com.example.apitarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository para operações de banco de dados da entidade Tarefa
 * Desenvolvido por: THALLES DANIEL DE CARVALHO SOARES - RU: 4711386
 */
@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    
    // Métodos customizados podem ser adicionados aqui se necessário
    // Por exemplo: buscar tarefas por responsável, por data, etc.
}
