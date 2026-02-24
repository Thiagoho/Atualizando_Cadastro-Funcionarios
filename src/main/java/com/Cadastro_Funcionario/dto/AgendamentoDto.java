package com.Cadastro_Funcionario.dto;

import java.time.LocalDateTime;

import com.Cadastro_Funcionario.model.Agendamento;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AgendamentoDto {
	private Long id;
	private LocalDateTime dataHora;
	private Long clienteId;
	private Long servicoId;
	
	public AgendamentoDto(Agendamento agendamento) {
		this.id = agendamento.getId();
		this.dataHora = agendamento.getDataHora();
		this.clienteId = agendamento.getCliente().getId();
		this.servicoId = agendamento.getServico().getId();
	}

}
