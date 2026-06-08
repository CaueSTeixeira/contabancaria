package com.trabalho.contabancaria.service;

import com.trabalho.contabancaria.model.ContaBancariaVersionada;
import com.trabalho.contabancaria.repository.ContaBancariaVersionadaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Service
public class ContaBancariaVersionadaService {

    private final ContaBancariaVersionadaRepository repository;

    public ContaBancariaVersionadaService(
            ContaBancariaVersionadaRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ContaBancariaVersionada depositar(Long id, BigDecimal valor) {
        ContaBancariaVersionada conta = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Conta não encontrada"));
        conta.setSaldo(conta.getSaldo().add(valor));
        return repository.save(conta);
    }

    @Transactional
    public ContaBancariaVersionada sacar(Long id, BigDecimal valor) {
        ContaBancariaVersionada conta = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Conta não encontrada"));
        if (conta.getSaldo().compareTo(valor) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }
        conta.setSaldo(conta.getSaldo().subtract(valor));
        return repository.save(conta);
    }

    public ContaBancariaVersionada buscar(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Conta não encontrada"));
    }
}