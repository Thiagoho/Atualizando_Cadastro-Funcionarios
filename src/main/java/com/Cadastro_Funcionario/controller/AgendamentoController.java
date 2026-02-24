package com.Cadastro_Funcionario.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.Cadastro_Funcionario.dto.AgendamentoDto;
import com.Cadastro_Funcionario.service.AgendamentoService;

@RestController
@RequestMapping("/agendamentos")
public class AgendamentoController {
	private final AgendamentoService service;
	
	public AgendamentoController(AgendamentoService service ) {
		this.service = service;
	}
	// Listar todos
	@GetMapping
	public List<AgendamentoDto> listar() {
		return service.listarTodos();
	}
	
	// Busca por ID
	@GetMapping("/{id}")
	public AgendamentoDto buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	// criar Agendamento
	@PostMapping
	public AgendamentoDto criar(@RequestBody AgendamentoDto dto) {
		return service.criar(dto);
	}
	
	// Atualizar Agendamento
   @PutMapping("/{id}")
    public AgendamentoDto atualizar(@PathVariable Long id, @RequestBody AgendamentoDto dto) {
        return service.atualizar(id, dto);
    }

	// Deletar Agendamento	
	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Long id) {
		service.deletar(id);
	}
	

}
