package com.kaua.bytebank_patterns.service;

import com.kaua.bytebank_patterns.model.Conta;
import com.kaua.bytebank_patterns.model.TipoConta;
import com.kaua.bytebank_patterns.repository.ContaRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class ContaService {

    private final ContaRepository contaRepository;
    private final TarifaService tarifaService;

    public ContaService(ContaRepository contaRepository, TarifaService tarifaService) {
        this.contaRepository = contaRepository;
        this.tarifaService = tarifaService;
    }

    public Conta criarConta(String titular, TipoConta tipoConta, double saldoInicial) {
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("Titular invalido");
        }

        if (saldoInicial < 0) {
            throw new IllegalArgumentException("Saldo inicial invalido");
        }

        return contaRepository.salvar(titular, tipoConta, saldoInicial);
    }

    public Collection<Conta> listarContas() {
        return contaRepository.listarTodas();
    }

    public Conta buscarConta(Long id) {
        return contaRepository.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Conta nao encontrada"));
    }

    public Conta depositar(Long id, double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor invalido");
        }

        Conta conta = buscarConta(id);
        conta.depositar(valor);
        return conta;
    }

    public Conta sacar(Long id, double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor invalido");
        }

        Conta conta = buscarConta(id);
        double tarifa = tarifaService.calcularTarifa(conta.getTipoConta(), valor);
        double valorTotal = valor + tarifa;

        boolean saqueRealizado = conta.sacar(valorTotal);

        if (!saqueRealizado) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }

        return conta;
    }
}