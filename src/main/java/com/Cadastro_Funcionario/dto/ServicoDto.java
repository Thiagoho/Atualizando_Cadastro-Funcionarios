package com.Cadastro_Funcionario.dto;

import java.math.BigDecimal;

import com.Cadastro_Funcionario.model.Servico;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServicoDto {
	private Long id;
	private String nome;
	private BigDecimal preco;
	
	public ServicoDto(Servico servico) {
		this.id = servico.getId();
		this.nome = servico.getNome();
		this.preco = servico.getPreco();
	}
	

}
