package com.fiap.restapi.controller;

import com.fiap.restapi.model.Aluno;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/alunos")
public class AlunoController {
    private List<Aluno> alunos = new ArrayList<>(
            Arrays.asList(new Aluno(1l, "Maria", "ADS"),
                    new Aluno(2l, "João", "Engenharia de Software"))
    );

    @GetMapping
    public List<Aluno> listar() {
        return alunos;
    }

    @GetMapping("/{id}")
    public Aluno buscar(@PathVariable Long id) {
        return alunos.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Aluno adicionar(@RequestBody Aluno aluno) {
        aluno.setId((long) (alunos.size() + 1)); // Corrigido aqui
        alunos.add(aluno); // Corrigido aqui
        return aluno;
    }

    // PUT - atualizar
    @PutMapping("/{id}")
    public Aluno atualizar(@PathVariable Long id, @RequestBody Aluno alunoAtualizado) {
        Aluno aluno = buscar(id);
        if (aluno != null) {
            aluno.setNome(alunoAtualizado.getNome());
            aluno.setCurso(alunoAtualizado.getCurso());
        }
        return aluno;
    }

    // DELETE - remover
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        alunos.removeIf(a -> a.getId().equals(id));
    }
}
