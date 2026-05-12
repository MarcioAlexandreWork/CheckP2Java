package br.com.fiapbank.model.ValueObjects;

import java.math.BigDecimal;

public class Dinheiro {

    private BigDecimal valor;

    public Dinheiro(BigDecimal valor) {
        this.valor = valor;
    }


    public Dinheiro somar(Dinheiro outro) {
        return new Dinheiro(
                valor.add(outro.getValor())
        );
    }

    public Dinheiro subtrair(Dinheiro outro) {
        return new Dinheiro(
                valor.subtract(outro.getValor())
        );

    }

    public Boolean menorQue(Dinheiro outro) {
        return valor.compareTo(outro.getValor()) < 0;
    }

    public Boolean maiorQue(Dinheiro outro) {
        return valor.compareTo(outro.getValor()) > 0;
    }


    public BigDecimal getValor() {
        return valor;
    }
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}

