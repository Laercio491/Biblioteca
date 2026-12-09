package br.edu.ifsuldeminas.mch.biblioteca.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "funcionarios")
public class Funcionario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank(message = "O nome e obrigatorio")
	@Size(max = 100, message = "O nome deve ter no maximo 100 caracteres")
	private String nome;

	@NotBlank(message = "O CPF e obrigatorio")
	@Size(min = 11, max = 14, message = "O CPF deve ter entre 11 e 14 caracteres")
	private String cpf;

	@NotBlank(message = "O email e obrigatorio")
	@Email(message = "Informe um email valido")
	@Column(nullable = false, unique = true)
	private String email;

	@NotBlank(message = "A senha e obrigatoria")
	@Column(nullable = false)
	private String senha;

	@NotBlank(message = "O cargo e obrigatorio")
	@Size(max = 60, message = "O cargo deve ter no maximo 60 caracteres")
	private String cargo;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
}
