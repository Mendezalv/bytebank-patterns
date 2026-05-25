package com.kaua.bytebank_patterns.model;

public class Conta {

    private Long id;
    private String titular;
    private TipoConta tipoConta;
    private double saldo;

    public Conta(Long id, String titular, TipoConta tipoConta, double saldo) {
        this.id = id;
        this.titular = titular;
        this.tipoConta = tipoConta;
        this.saldo = saldo;
    }

    public Long getId() {
        return id;
    }

    public String getTitular() {
        return titular;
    }

    public TipoConta getTipoConta() {
        return tipoConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            this.saldo -= valor;
            return true;
        }
        return false;
    }
}