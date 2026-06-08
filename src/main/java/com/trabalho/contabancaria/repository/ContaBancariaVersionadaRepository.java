package com.trabalho.contabancaria.repository;

import com.trabalho.contabancaria.model.ContaBancariaVersionada;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaBancariaVersionadaRepository 
    extends JpaRepository<ContaBancariaVersionada, Long> {
}