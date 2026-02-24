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

import com.Cadastro_Funcionario.dto.ClienteDto;
import com.Cadastro_Funcionario.service.ClienteService;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
	private final ClienteService service;
	
	public ClienteController(ClienteService service) {
		this.service = service;
		
	}
	
	// Listar Todos
	@GetMapping
	public List<ClienteDto> listar() {
		return service.listarTodos();
		
	}
	
	// Buscar Por ID
	@GetMapping("/{ìd}")
	public ClienteDto buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	//Criar
	@PostMapping
	public ClienteDto criar(@RequestBody ClienteDto dto) {
		return service.criar(dto);
	}
	
	// Atualizar
	@PutMapping("/{id}")
	public ClienteDto atualizar(@PathVariable Long id, @RequestBody ClienteDto dto) {
		return service.atualizar(id, dto);
	}
	
	// Deletar 
	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Long id) {
		service.deletar(id);
	}
}
