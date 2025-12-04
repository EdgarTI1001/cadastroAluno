package dev.nero.cadastroAluno.controller.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.nero.cadastroAluno.domain.Aluno;
import dev.nero.cadastroAluno.services.AlunoService;

@RestController
@RequestMapping("/api/alunos")
public class AlunoRestController {
	@Autowired
	AlunoService alunoService;

	@GetMapping
	public ResponseEntity<List<Aluno>> findAll() {
		return ResponseEntity.ok(alunoService.findAll());
	}
}