package dev.nero.cadastroAluno.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.nero.cadastroAluno.domain.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, String> {

}