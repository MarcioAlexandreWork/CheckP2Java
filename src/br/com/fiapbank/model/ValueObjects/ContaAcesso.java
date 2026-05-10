package br.com.fiapbank.model.ValueObjects;

public class ContaAcesso {

    public Integer MAXIMO_TENTATIVAS = 3;

    private String senha;
    private Integer tentativas;
    private Boolean bloqueado;



    public ContaAcesso(String senha){
        this.senha = senha;
    }
    public Boolean validarSenha(String senha){
        if(this.senha.equals(senha)){
            return true;
        }
        else{
            tentativas=tentativas-1;
            return false;
        }
    }

}
