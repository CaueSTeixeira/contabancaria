package com.trabalho.contabancaria.controller;

import com.trabalho.contabancaria.model.ContaBancaria;
import com.trabalho.contabancaria.service.ContaBancariaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/contas")
public class ContaBancariaController {

    private final ContaBancariaService service;

    public ContaBancariaController(ContaBancariaService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContaBancaria> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @PostMapping("/{id}/deposito")
    public ResponseEntity<ContaBancaria> depositar(
            @PathVariable Long id,
            @RequestBody Map<String, BigDecimal> body) {
        return ResponseEntity.ok(service.depositar(id, body.get("valor")));
    }

    @PostMapping("/{id}/saque")
    public ResponseEntity<ContaBancaria> sacar(
            @PathVariable Long id,
            @RequestBody Map<String, BigDecimal> body) {
        return ResponseEntity.ok(service.sacar(id, body.get("valor")));
    }
}