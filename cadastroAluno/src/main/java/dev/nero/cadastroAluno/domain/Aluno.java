package dev.nero.cadastroAluno.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "ALUNO")
@Data
@EqualsAndHashCode(of = "cpf")
@NoArgsConstructor
@ToString
@AllArgsConstructor
public class Aluno {

	@Id
	private String cpf;

	private String nome;

	private String email;

	private Integer idade;

	private String telefone;

	private String endereco;

	private String cidade;

	private String estado;

	private String curso;

	private Integer ano_ingresso;

	private String matricula;

	private String sexo;

	private String data_nascimento;
}