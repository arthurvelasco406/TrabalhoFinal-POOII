package br.org.churcherp.churcherpbeta.enums;

import java.util.ArrayList;

public enum Status {
    ATIVO("Ativo"),
    VISITANTE("Visitante"),
    DESLIGADO("Desligado"),
    TRANSFERIDO("Transferido");

    private String descricao;

    private Status(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public static ArrayList<String> getValores() {
        ArrayList ret = new ArrayList<>();
        for (Status s : Status.values()) {
            ret.add(s.getDescricao());
        }
        return ret;
    }
    
    public static Status fromDescricao(String descricao){
        for(Status status : Status.values()){
            if(status.getDescricao().equals(descricao)){
                return status;
            }
        }
        return null;
    }
}
