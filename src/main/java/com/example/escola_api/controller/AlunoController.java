package com.example.escola_api.controller;

import com.example.escola_api.model.Aluno;
import com.example.escola_api.repository.AlunoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@RestController
@RequestMapping("/api/alunos")
@CrossOrigin(origins = "*") // libera uso do front local
public class AlunoController {

    private final AlunoRepository repo;

    public AlunoController(AlunoRepository repo) {
        this.repo = repo;
    }

    private BigDecimal calcularMedia(Aluno a) {
        BigDecimal t = a.getTrabalho() == null ? BigDecimal.ZERO : a.getTrabalho();
        BigDecimal p = a.getProva() == null ? BigDecimal.ZERO : a.getProva();
        BigDecimal media = t.multiply(new BigDecimal("0.4"))
                .add(p.multiply(new BigDecimal("0.6")))
                .setScale(2, RoundingMode.HALF_UP);
        return media;
    }

    @GetMapping
    public List<Aluno> listar() {
        return repo.findAll();
    }

    @GetMapping("/search")
    public List<Aluno> buscar(@RequestParam("q") String q) {
        return repo.findByNomeAlunoContainingIgnoreCase(q);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aluno> buscarPorId(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Aluno criar(@RequestBody Aluno aluno) {
        aluno.setMedia(calcularMedia(aluno));
        return repo.save(aluno);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aluno> atualizar(@PathVariable Long id, @RequestBody Aluno body) {
        return repo.findById(id)
                .map(a -> {
                    a.setNomeAluno(body.getNomeAluno());
                    a.setMateria(body.getMateria());
                    a.setFaltas(body.getFaltas());
                    a.setTrabalho(body.getTrabalho());
                    a.setProva(body.getProva());
                    a.setMedia(calcularMedia(a));
                    return ResponseEntity.ok(repo.save(a));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
