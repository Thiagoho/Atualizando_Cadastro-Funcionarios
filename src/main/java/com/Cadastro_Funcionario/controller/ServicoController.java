package com.Cadastro_Funcionario.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Cadastro_Funcionario.dto.ServicoDto;
import com.Cadastro_Funcionario.service.ServicoService;


@RestController
@RequestMapping("/servicos")
public class ServicoController {

	private final ServicoService servico;
	
	public ServicoController(ServicoService servico) {
		this.servico = servico;
	}
	
	// Listar Todos
	@GetMapping
	public List<ServicoDto> listar(){
		return servico.listarTodos();
	}
	
	// Buscar por Id
	@GetMapping("/{id}")
	public ServicoDto buscarPorId(@PathVariable Long id) {
		return servico.buscarPorId(id);
	}
	
	// Criar Serviço
	@PostMapping
	public ServicoDto criar(@RequestBody ServicoDto dto) {
		return servico.criar(dto);
	}
	
	// Atualizar Serviço
	@PutMapping("/{id}")
	public ServicoDto atualizar(@PathVariable Long id, @RequestBody ServicoDto dto) {
		return servico.atualizar(id, dto);
	}
	
	// Deletar Serviço
	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Long id) {
		servico.deletar(id);
	
	}
	
}

