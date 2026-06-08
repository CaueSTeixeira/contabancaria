package com.trabalho.contabancaria.repository;

import com.trabalho.contabancaria.model.ContaBancaria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaBancariaRepository 
    extends JpaRepository<ContaBancaria, Long> {
}