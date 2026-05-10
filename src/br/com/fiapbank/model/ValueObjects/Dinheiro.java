package br.com.fiapbank.model.ValueObjects;

import java.math.BigDecimal;

public class Dinheiro {

    private BigDecimal valor;

    public Dinheiro(BigDecimal valor){
        this.valor = valor;
    }

    public Boolean menorQue(Dinheiro outro){
        return valor.compareTo(outro.getValor())<0;
    }

    public Boolean maiorQue(Dinheiro outro){
        return valor.compareTo(outro.getValor())>0;
    }

    public Dinheiro somar(Dinheiro outro) {
        return new Dinheiro(
                valor.add(outro.getValor())
        );
    }

    public Dinheiro subtrair(Dinheiro outro){
        return new Dinheiro(
                valor.subtract(outro.getValor())
        );

    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public BigDecimal getValor() {
        return valor;
    }
}
