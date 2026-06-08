package com.trabalho.contabancaria.controller;

import com.trabalho.contabancaria.model.ContaBancariaVersionada;
import com.trabalho.contabancaria.service.ContaBancariaVersionadaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/contas-versionadas")
public class ContaBancariaVersionadaController {

    private final ContaBancariaVersionadaService service;

    public ContaBancariaVersionadaController(
            ContaBancariaVersionadaService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContaBancariaVersionada> buscar(
            @PathVariable Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @PostMapping("/{id}/deposito")
    public ResponseEntity<?> depositar(
            @PathVariable Long id,
            @RequestBody Map<String, BigDecimal> body) {
        try {
            return ResponseEntity.ok(service.depositar(id, body.get("valor")));
        } catch (ObjectOptimisticLockingFailureException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body("Conflito detectado. Tente novamente.");
        }
    }

    @PostMapping("/{id}/saque")
    public ResponseEntity<?> sacar(
            @PathVariable Long id,
            @RequestBody Map<String, BigDecimal> body) {
        try {
            return ResponseEntity.ok(service.sacar(id, body.get("valor")));
        } catch (ObjectOptimisticLockingFailureException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body("Conflito detectado. Tente novamente.");
        }
    }
}