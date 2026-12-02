package br.org.churcherp.churcherpbeta.enums;

import java.util.ArrayList;

public enum Sexo {
    MASCULINO("Masculino"),
    FEMININO("Feminino");

    private String descricao;

    private Sexo(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public static ArrayList<String> getValores() {
        ArrayList<String> ret = new ArrayList<>();
        for (Sexo s : Sexo.values()) {
            ret.add(s.getDescricao());
        }
        return ret;
    }

    public static Sexo fromDescricao(String descricao) {
        for (Sexo sexo : Sexo.values()) {
            if (sexo.getDescricao().equals(descricao)) {
                return sexo;
            }
        }
        return null;
    }
}
