package com.kaua.bytebank_patterns.strategy;

import com.kaua.bytebank_patterns.model.TipoConta;

public interface TarifaStrategy {

    TipoConta getTipoConta();

    double calcularTarifa(double valor);
}