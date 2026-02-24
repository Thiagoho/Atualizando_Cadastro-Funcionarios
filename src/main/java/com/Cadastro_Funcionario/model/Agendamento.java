package com.Cadastro_Funcionario.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;
@Getter
@Setter
@EqualsAndHashCode(of = "id")

@Entity
@Table(name = "agendamentos")
public class Agendamento {
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private LocalDateTime dataHora;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "cliente_id", nullable = false)
	private Cliente cliente;
	
	
	@ManyToOne(fetch = FetchType.LAZY)	
	@JoinColumn(name = "servico_id", nullable = false)
	private Servico servico;
	
	public Agendamento() {}
	
	public Agendamento(LocalDateTime dataHora, Cliente cliente, Servico servico) {
		this.dataHora = dataHora;
		this.cliente = cliente;
		this.servico = servico;
	}
}
