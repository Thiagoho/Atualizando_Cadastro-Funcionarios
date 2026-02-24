package com.Cadastro_Funcionario.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@EqualsAndHashCode(of = "id")
@Entity
@Table(name = "servicos")
public class Servico {
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Nome do serviço é obrigatório.")
	@Column(nullable = false, length = 120)
	private String nome;
	
	@NotBlank(message = "Preço é obrigatório")
	@DecimalMin(value = "0.0", inclusive = false, message = "Preço deve ser maior que zero")
	private BigDecimal preco;
	
	public Servico() {}
	public Servico(String nome, BigDecimal preco) {
		this.nome = nome;
		this.preco = preco;
	}

}
