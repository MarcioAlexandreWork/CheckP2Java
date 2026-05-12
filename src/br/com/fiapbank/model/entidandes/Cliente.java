package br.com.fiapbank.model.entidandes;

public class Cliente {

    private final String nomeCompleto;


    public Cliente(String nomeCompleto){
        this.nomeCompleto=nomeCompleto;
    }

    public String obterPrimeiroNome(){
        return nomeCompleto.split("")[0];
    }
    public String getNomeCompleto(){
        return nomeCompleto;
    }
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

}
