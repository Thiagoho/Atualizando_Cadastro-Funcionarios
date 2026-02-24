package com.Cadastro_Funcionario.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.Cadastro_Funcionario.dto.AgendamentoDto;
import com.Cadastro_Funcionario.model.Agendamento;
import com.Cadastro_Funcionario.model.Cliente;
import com.Cadastro_Funcionario.model.Servico;
import com.Cadastro_Funcionario.repository.AgendamentoRepository;
import com.Cadastro_Funcionario.repository.ClienteRepository;
import com.Cadastro_Funcionario.repository.ServicoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final ClienteRepository clienteRepository;
    private final ServicoRepository servicoRepository;

    public AgendamentoDto criar(AgendamentoDto dto) {
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado!"));

        Servico servico = servicoRepository.findById(dto.getServicoId())
                .orElseThrow(() -> new RuntimeException("Serviço não encontrado!"));

        Agendamento agendamento = new Agendamento(dto.getDataHora(), cliente, servico);
        agendamento = agendamentoRepository.save(agendamento);

        return new AgendamentoDto(agendamento);
    }

    public List<AgendamentoDto> listarTodos() {
        return agendamentoRepository.findAll()
                .stream()
                .map(AgendamentoDto::new)
                .collect(Collectors.toList());
    }

    public AgendamentoDto buscarPorId(Long id) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado."));
        return new AgendamentoDto(agendamento);
    }

    public AgendamentoDto atualizar(Long id, AgendamentoDto dto) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado."));

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado."));

        Servico servico = servicoRepository.findById(dto.getServicoId())
                .orElseThrow(() -> new RuntimeException("Serviço não encontrado."));

        agendamento.setDataHora(dto.getDataHora());
        agendamento.setCliente(cliente);
        agendamento.setServico(servico);

        agendamento = agendamentoRepository.save(agendamento);
        return new AgendamentoDto(agendamento);
    }

    public void deletar(Long id) {
        if (!agendamentoRepository.existsById(id)) {
            throw new RuntimeException("Agendamento não encontrado.");
        }
        agendamentoRepository.deleteById(id);
    }
}