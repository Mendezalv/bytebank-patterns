package com.kaua.bytebank_patterns.strategy;

import com.kaua.bytebank_patterns.model.TipoConta;
import org.springframework.stereotype.Component;

@Component
public class TarifaContaInvestimento implements TarifaStrategy {

    @Override
    public TipoConta getTipoConta() {
        return TipoConta.INVESTIMENTO;
    }

    @Override
    public double calcularTarifa(double valor) {
        return valor * 0.01;
    }
}