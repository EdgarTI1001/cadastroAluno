package dev.nero.cadastroAluno.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dev.nero.cadastroAluno.domain.Aluno;
import dev.nero.cadastroAluno.repositories.AlunoRepository;

@Service
public class AlunoService {
	@Autowired
	AlunoRepository alunoRepo;

	public List<Aluno> findAll() {
		return alunoRepo.findAll();
	}
}