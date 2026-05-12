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
        if(!(isBloqueado())) { //Faz uso da função isBloqueado para ver se bloqueado é true ou false
                                //Caso não esteja bloqueado, irá prosseguir com o procedimento
            if (this.senha.equals(senha)) {
                return true;
            } else {
                tentativas = tentativas + 1;
                if(tentativas==3){
                    Boolean bloqueado = Boolean.TRUE; //Se atingir o limite, é bloqueado na hora
                }
                return false;
            }
        }
        else{ //Caso esteja bloqueado, irá retornar falso
            return false;
        }
    }

    public Boolean isBloqueado(){
        return bloqueado.equals(true);
    }
    public void resetarTentativas(){
        tentativas=0;
        Boolean bloqueado = Boolean.FALSE;
    }
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

}
