package com.Cadastro_Funcionario.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.Cadastro_Funcionario.dto.ClienteDto;
import com.Cadastro_Funcionario.model.Cliente;
import com.Cadastro_Funcionario.repository.ClienteRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteDto criar(ClienteDto dto) {
        Cliente cliente = new Cliente(dto.getNome(), dto.getEmail(), dto.getTelefone());
        cliente = clienteRepository.save(cliente);
        return new ClienteDto(cliente);
    }

    public List<ClienteDto> listarTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(ClienteDto::new)
                .collect(Collectors.toList());
    }

    public ClienteDto buscarPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        return new ClienteDto(cliente);
    }

    public ClienteDto atualizar(Long id, ClienteDto dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        cliente.setNome(dto.getNome());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefone(dto.getTelefone());

        cliente = clienteRepository.save(cliente);
        return new ClienteDto(cliente);
    }

    public void deletar(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente não encontrado para exclusão");
        }
        clienteRepository.deleteById(id);
    }
}