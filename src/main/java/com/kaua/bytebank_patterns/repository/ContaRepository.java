package com.kaua.bytebank_patterns.repository;

import com.kaua.bytebank_patterns.model.Conta;
import com.kaua.bytebank_patterns.model.TipoConta;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class ContaRepository {

    private final Map<Long, Conta> contas = new HashMap<>();
    private Long proximoId = 1L;

    public Conta salvar(String titular, TipoConta tipoConta, double saldoInicial) {
        Conta conta = new Conta(proximoId, titular, tipoConta, saldoInicial);
        contas.put(proximoId, conta);
        proximoId++;
        return conta;
    }

    public Optional<Conta> buscarPorId(Long id) {
        return Optional.ofNullable(contas.get(id));
    }

    public Collection<Conta> listarTodas() {
        return contas.values();
    }
}