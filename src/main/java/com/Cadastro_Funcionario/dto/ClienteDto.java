package com.Cadastro_Funcionario.dto;

import com.Cadastro_Funcionario.model.Cliente;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClienteDto {
	private Long id;
	private String nome;
	
	private String email;
	
	private String telefone;


	public ClienteDto(Cliente cliente) {
		this.id = cliente.getId();
		this.nome = cliente.getNome();
		this.email = cliente.getEmail();
		this.telefone = cliente.getTelefone();
		
	}
}