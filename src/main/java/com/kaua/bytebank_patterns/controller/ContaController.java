package com.kaua.bytebank_patterns.controller;

import com.kaua.bytebank_patterns.dto.ContaRequest;
import com.kaua.bytebank_patterns.dto.OperacaoRequest;
import com.kaua.bytebank_patterns.facade.BancoFacade;
import com.kaua.bytebank_patterns.model.Conta;
import com.kaua.bytebank_patterns.model.TipoConta;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Locale;

@RestController
@RequestMapping("/contas")
public class ContaController {

    private final BancoFacade bancoFacade;

    public ContaController(BancoFacade bancoFacade) {
        this.bancoFacade = bancoFacade;
    }

    @PostMapping
    public ResponseEntity<?> criarConta(@RequestBody ContaRequest request) {
        try {
            TipoConta tipoConta = TipoConta.valueOf(request.tipoConta().toUpperCase(Locale.ROOT));

            Conta conta = bancoFacade.criarConta(
                    request.titular(),
                    tipoConta,
                    request.saldoInicial()
            );

            return ResponseEntity.ok(conta);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public Collection<Conta> listarContas() {
        return bancoFacade.listarContas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarConta(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(bancoFacade.buscarConta(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{id}/depositar")
    public ResponseEntity<?> depositar(@PathVariable Long id, @RequestBody OperacaoRequest request) {
        try {
            return ResponseEntity.ok(bancoFacade.depositar(id, request.valor()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{id}/sacar")
    public ResponseEntity<?> sacar(@PathVariable Long id, @RequestBody OperacaoRequest request) {
        try {
            return ResponseEntity.ok(bancoFacade.sacar(id, request.valor()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}/saldo")
    public ResponseEntity<?> consultarSaldo(@PathVariable Long id) {
        try {
            Conta conta = bancoFacade.buscarConta(id);
            return ResponseEntity.ok(conta.getSaldo());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}