package br.com.fiapbank.model.entidandes;

import br.com.fiapbank.model.ValueObjects.ContaAcesso;
import br.com.fiapbank.model.ValueObjects.Dinheiro;
import br.com.fiapbank.model.enumeracoes.TipoMovimentacao;
import br.com.fiapbank.model.entidandes.Movimentacao;

import java.time.LocalDateTime;

public class ContaCorrente extends Conta{


    private final Double TAXA_MANUTENCAO = -25.00;

    public ContaCorrente(Cliente cliente, Dinheiro saldo, Double taxa, ContaAcesso contaAcesso) {
        super(cliente, saldo, contaAcesso);
        this.taxa = TAXA_MANUTENCAO;
    }



    public void aplicarTaxaMensal(){
        new Movimentacao(LocalDateTime.now(), );

    }
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
