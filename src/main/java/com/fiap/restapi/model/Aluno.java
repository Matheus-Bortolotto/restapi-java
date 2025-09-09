package com.fiap.restapi.model;

import lombok.Data;

@Data
public class Aluno {
    private Long id;
    private String nome;
    private String curso;

    // Construtor
    public Aluno(Long id, String nome, String curso) {
        this.id = id;
        this.nome = nome;
        this.curso = curso;
    }



    // Método toString (para facilitar a exibição de informações do objeto)
    @Override
    public String toString() {
        return "Aluno{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", curso='" + curso + '\'' +
                '}';
    }

    // Método equals (para comparar dois objetos Aluno)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Aluno aluno = (Aluno) o;
        return id.equals(aluno.id);
    }

    // Método hashCode (importante quando você sobrescreve equals)
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
