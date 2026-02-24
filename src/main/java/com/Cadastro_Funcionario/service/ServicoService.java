package com.Cadastro_Funcionario.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.Cadastro_Funcionario.dto.ServicoDto;
import com.Cadastro_Funcionario.model.Servico;
import com.Cadastro_Funcionario.repository.ServicoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ServicoService {

    private final ServicoRepository servicoRepository;

    public ServicoDto criar(ServicoDto dto) {
        Servico servico = new Servico(dto.getNome(), dto.getPreco());
        servico = servicoRepository.save(servico);
        return new ServicoDto(servico);
    }

    public List<ServicoDto> listarTodos() {
        return servicoRepository.findAll()
                .stream()
                .map(ServicoDto::new)
                .collect(Collectors.toList());
    }

    public ServicoDto buscarPorId(Long id) {
        Servico servico = servicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serviço não encontrado"));
        return new ServicoDto(servico);
    }

    public ServicoDto atualizar(Long id, ServicoDto dto) {
        Servico servico = servicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serviço de atualização não encontrado."));

        servico.setNome(dto.getNome());
        servico.setPreco(dto.getPreco());

        servico = servicoRepository.save(servico);
        return new ServicoDto(servico);
    }

    public void deletar(Long id) {
        servicoRepository.deleteById(id);
    }
}