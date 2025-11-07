package com.example.escola_api.repository;

import com.example.escola_api.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    List<Aluno> findByNomeAlunoContainingIgnoreCase(String q);
}
