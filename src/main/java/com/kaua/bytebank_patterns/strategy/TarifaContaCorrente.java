package com.kaua.bytebank_patterns.strategy;

import com.kaua.bytebank_patterns.model.TipoConta;
import org.springframework.stereotype.Component;

@Component
public class TarifaContaCorrente implements TarifaStrategy {

    @Override
    public TipoConta getTipoConta() {
        return TipoConta.CORRENTE;
    }

    @Override
    public double calcularTarifa(double valor) {
        return valor * 0.02;
    }
}