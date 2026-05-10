package br.com.fiapbank.model.entidandes;

import br.com.fiapbank.model.ValueObjects.ContaAcesso;
import br.com.fiapbank.model.ValueObjects.Dinheiro;

public class ContaCorrente extends Conta{


    private final Double TAXA_MANUTENCAO = -25.00;

    public ContaCorrente(Cliente cliente, ContaAcesso contaAcesso, Dinheiro dinheiro, Double taxa) {
        super(cliente, contaAcesso, dinheiro, taxa);


    }


    public void aplicarTaxaMensal(){
        Conta
    }

}
