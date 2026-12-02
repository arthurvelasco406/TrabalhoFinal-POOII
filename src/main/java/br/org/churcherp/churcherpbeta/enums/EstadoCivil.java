package br.org.churcherp.churcherpbeta.enums;

import java.util.ArrayList;

public enum EstadoCivil {
    SOLTEIRO("Solteiro"),
    CASADO("Casado"),
    VIUVO("Viúvo"),
    OUTRO("Outro");

    private String descricao;

    private EstadoCivil(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public static ArrayList<String> getValores() {
        ArrayList ret = new ArrayList<>();
        for (EstadoCivil e : EstadoCivil.values()) {
            ret.add(e.getDescricao());
        }
        return ret;
    }

    public static EstadoCivil fromDescricao(String descricao) {
        for (EstadoCivil eCivil : EstadoCivil.values()) {
            if (eCivil.getDescricao().equals(descricao)) {
                return eCivil;
            }
        }
        return null;
    }

}
