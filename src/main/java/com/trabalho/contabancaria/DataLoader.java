package com.trabalho.contabancaria;

import com.trabalho.contabancaria.model.ContaBancaria;
import com.trabalho.contabancaria.model.ContaBancariaVersionada;
import com.trabalho.contabancaria.repository.ContaBancariaRepository;
import com.trabalho.contabancaria.repository.ContaBancariaVersionadaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DataLoader implements CommandLineRunner {

    private final ContaBancariaRepository repository;
    private final ContaBancariaVersionadaRepository repositoryVersionada;

    public DataLoader(ContaBancariaRepository repository,
                      ContaBancariaVersionadaRepository repositoryVersionada) {
        this.repository = repository;
        this.repositoryVersionada = repositoryVersionada;
    }

    @Override
    public void run(String... args) {
        ContaBancaria conta = new ContaBancaria();
        conta.setTitular("Teste");
        conta.setSaldo(new BigDecimal("1000.00"));
        repository.save(conta);

        ContaBancariaVersionada contaV = new ContaBancariaVersionada();
        contaV.setTitular("Teste");
        contaV.setSaldo(new BigDecimal("1000.00"));
        repositoryVersionada.save(contaV);

        System.out.println("✅ Contas criadas com saldo R$1000,00 cada!");
    }
}