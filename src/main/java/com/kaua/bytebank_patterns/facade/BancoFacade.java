package com.kaua.bytebank_patterns.facade;

import com.kaua.bytebank_patterns.model.Conta;
import com.kaua.bytebank_patterns.model.TipoConta;
import com.kaua.bytebank_patterns.service.ContaService;
import org.springframework.stereotype.Component;

import java.util.Collection;

@Component
public class BancoFacade {

    private final ContaService contaService;

    public BancoFacade(ContaService contaService) {
        this.contaService = contaService;
    }

    public Conta criarConta(String titular, TipoConta tipoConta, double saldoInicial) {
        return contaService.criarConta(titular, tipoConta, saldoInicial);
    }

    public Collection<Conta> listarContas() {
        return contaService.listarContas();
    }

    public Conta buscarConta(Long id) {
        return contaService.buscarConta(id);
    }

    public Conta depositar(Long id, double valor) {
        return contaService.depositar(id, valor);
    }

    public Conta sacar(Long id, double valor) {
        return contaService.sacar(id, valor);
    }
}