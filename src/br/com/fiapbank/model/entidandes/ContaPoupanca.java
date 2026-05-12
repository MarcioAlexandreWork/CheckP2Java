package br.com.fiapbank.model.entidandes;

import br.com.fiapbank.model.ValueObjects.Dinheiro;

public class ContaPoupanca extends Conta{

    private final Double RENDIMENTO_MENSAL = 1.0;


    public ContaPoupanca(Cliente cliente, Dinheiro saldo) {
        super();
        this.cliente = getCliente();
        this.saldo = getSaldo();
    }


    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}