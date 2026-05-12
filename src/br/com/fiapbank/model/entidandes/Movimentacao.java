package br.com.fiapbank.model.entidandes;

import br.com.fiapbank.model.ValueObjects.Dinheiro;
import br.com.fiapbank.model.enumeracoes.TipoMovimentacao;

import java.time.LocalDateTime;



public class Movimentacao {

    private LocalDateTime dataHora;
    private Dinheiro valor;
    private TipoMovimentacao tipo;


    public Movimentacao(LocalDateTime dataHora, Dinheiro valor, TipoMovimentacao tipo){
        this.dataHora = dataHora;
        this.valor = valor;
        this.tipo = tipo;
    }

    public LocalDateTime getDataHora(){
        return dataHora;
    }
    public Dinheiro getValor(){
        return valor;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
