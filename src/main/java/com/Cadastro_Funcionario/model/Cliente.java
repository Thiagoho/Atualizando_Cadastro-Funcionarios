package com.Cadastro_Funcionario.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter

@EqualsAndHashCode(of= "id")
@Entity
@Table(name = "cliente", 
				uniqueConstraints = {
						@UniqueConstraint(columnNames= "email") 
				})
public class Cliente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Nome é obrigatorio")
	@Column(nullable = false, length = 120)
	private String nome;
	
	@Email(message = "Email inválido")
	@NotBlank(message = "Email é obrigatório")
	@Column(nullable = false, length = 150, unique = true)
	private String email;
	
	@NotBlank(message = "Telefone é obrigatorio!")
	@Size(min = 10, message = "Telefone deve ter no mínimo 10 digitos")
	@Column(nullable = false, length = 20)
	private String telefone;
	
	public Cliente () {}
	
	
	public Cliente(String nome, String email, String telefone) {
		this.nome = nome;
		this.email = email;
		this.telefone = telefone;
	}
	
}
