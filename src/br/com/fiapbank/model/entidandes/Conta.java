package br.com.fiapbank.model.entidandes;

import br.com.fiapbank.model.ValueObjects.ContaAcesso;
import br.com.fiapbank.model.ValueObjects.Dinheiro;
import br.com.fiapbank.model.enumeracoes.StatusConta;
import br.com.fiapbank.model.enumeracoes.TipoMovimentacao;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public abstract class Conta {



    protected Cliente cliente;
    protected Dinheiro saldo;
    protected Double taxa;
    protected StatusConta status;
    protected LocalDate dataAbertura;
    protected ContaAcesso contaAcesso;
    protected List<Movimentacao> movimentacoes;

    public  Conta(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldo, Double taxa){
        this.cliente = cliente;
        this.contaAcesso = contaAcesso;
        this.saldo = saldo;
        this.taxa = taxa;

    }




    public void realizarSaque(Dinheiro valor){
        if(!(valor.maiorQue(saldo))) {
            Movimentacao saque = new Movimentacao(LocalDateTime.now(), valor, TipoMovimentacao.SAQUE);
            this.saldo = getSaldo().subtrair(valor);
        }
    }


    public void realziarDeposito(Dinheiro valor){
        Movimentacao deposito = new Movimentacao(LocalDateTime.now(), valor, TipoMovimentacao.DEPOSITO);
        this.saldo = getSaldo().somar(valor);
    }



    public void aplicarRegraDeTaxa(){

    }





    public ContaAcesso getContaAcesso(){
        return contaAcesso;
    }
    public Dinheiro getSaldo(){
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getDataAbertura(){
        return dataAbertura;
    }

    public StatusConta getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}

