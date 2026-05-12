package br.com.fiapbank.model.entidandes;

import java.time.LocalDate;
import java.util.UUID;

public abstract class BaseEntity {
    protected UUID id;
    protected LocalDate dataCriacao;



    protected BaseEntity(){
        this.id = UUID.randomUUID();
        this.dataCriacao = LocalDate.now();
    }
    public UUID getId(){
        return id;
    }

    public LocalDate getDataCriacao(){
        return dataCriacao;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
