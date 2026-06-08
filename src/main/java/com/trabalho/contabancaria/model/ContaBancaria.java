package com.trabalho.contabancaria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "conta_bancaria")
public class ContaBancaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titular;

    private BigDecimal saldo;

    // Getters
    public Long getId() { return id; }
    public String getTitular() { return titular; }
    public BigDecimal getSaldo() { return saldo; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTitular(String titular) { this.titular = titular; }
    public void setSaldo(BigDecimal saldo) { this.saldo = saldo; }
}