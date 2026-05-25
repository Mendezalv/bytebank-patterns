package com.kaua.bytebank_patterns.service;

import com.kaua.bytebank_patterns.model.TipoConta;
import com.kaua.bytebank_patterns.strategy.TarifaStrategy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarifaService {

    private final List<TarifaStrategy> estrategias;

    public TarifaService(List<TarifaStrategy> estrategias) {
        this.estrategias = estrategias;
    }

    public double calcularTarifa(TipoConta tipoConta, double valor) {
        return estrategias.stream()
                .filter(estrategia -> estrategia.getTipoConta() == tipoConta)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Tipo de conta invalido"))
                .calcularTarifa(valor);
    }
}