package br.com.fiapbank.model.entidandes;

import br.com.fiapbank.model.ValueObjects.ContaAcesso;
import br.com.fiapbank.model.ValueObjects.Dinheiro;

public class ContaPoupanca extends Conta{

    private Double RENDIMENTO_MENSAL = 1.0;


    public ContaPoupanca(Cliente cliente, ContaAcesso contaAcesso, Dinheiro dinheiro, Double taxa) {
        super(cliente, contaAcesso, dinheiro, taxa);
    }
}