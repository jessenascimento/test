package com.uninter.tarefas.repository;

import com.uninter.tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// Esta interface herda todos os métodos CRUD,como save, findById, findAll, delete, etc.)
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}