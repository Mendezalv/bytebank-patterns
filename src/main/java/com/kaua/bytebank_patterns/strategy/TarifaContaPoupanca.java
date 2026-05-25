package com.kaua.bytebank_patterns.strategy;

import com.kaua.bytebank_patterns.model.TipoConta;
import org.springframework.stereotype.Component;

@Component
public class TarifaContaPoupanca implements TarifaStrategy {

    @Override
    public TipoConta getTipoConta() {
        return TipoConta.POUPANCA;
    }

    @Override
    public double calcularTarifa(double valor) {
        return 0;
    }
}