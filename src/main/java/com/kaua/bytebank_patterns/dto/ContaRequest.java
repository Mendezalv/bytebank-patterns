package com.kaua.bytebank_patterns.dto;

public record ContaRequest(
        String titular,
        String tipoConta,
        double saldoInicial
) {
}