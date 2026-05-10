package br.com.fiapbank.model.entidandes;

import br.com.fiapbank.model.ValueObjects.ContaAcesso;
import br.com.fiapbank.model.ValueObjects.Dinheiro;
import br.com.fiapbank.model.enumeracoes.StatusConta;

import java.time.LocalDate;
import java.util.List;

public abstract class Conta {



    protected Cliente cliente;
    protected Dinheiro dinheiro;
    protected Double taxa;
    protected StatusConta status;
    protected LocalDate dataAbertura;
    protected ContaAcesso contaAcesso;
    protected List<Movimentacao> movimentacoes;

    public Conta(Cliente cliente, ContaAcesso contaAcesso,Dinheiro dinheiro, Double taxa){
        this.cliente = cliente;
        this.contaAcesso = contaAcesso;
        this.dinheiro = dinheiro;
        this.taxa = taxa;

    }


//        public void realizarSaque(Dinheiro valor){
//
//        }
//        public void realziarDeposito(Dinheiro valor){
//
//        }
//        public void aplicarRegraDeTaqxa(){
//
//        }
//        void deposita(Dinheiro valor){
//
//        }
//        public void sacar(Dinheiro valor){
//
//        }
//        public void registrarMovimentacao(TipoMovimentacao tipo){
//
//        }



    public ContaAcesso getContaAcesso(){
        return contaAcesso;
    }
    public Dinheiro getSaldo(){
        return dinheiro;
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
}

