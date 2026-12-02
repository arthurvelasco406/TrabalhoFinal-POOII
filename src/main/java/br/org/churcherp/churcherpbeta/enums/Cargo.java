package br.org.churcherp.churcherpbeta.enums;

import java.util.ArrayList;

public enum Cargo {
    SEM_CARGO("Sem cargo"),
    PARTICIPANTE_MINISTERIO("Participante"),
    DIACONO("Diácono"),
    PRESBITERO("Presbítero"),
    PORTEIRO("Porteiro"),
    LIDER("Líder"),
    PROFESSOR("Professor"),
    PASTOR("Pastor"),
    PRESIDENTE("Presidente"),
    PASTOR_PRESIDENTE("Pastor Presidente"),
    VICE_PRESIDENTE("Vice-presidente"),
    PASTOR_AUXILIAR("Pastor auxiliar"),
    TESOREIRO("Tesoureiro"),
    MINISTRO_LOUVOR("Ministro de Louvor");

    private String descricao;

    private Cargo(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public static ArrayList<String> getValores() {
        ArrayList<String> ret = new ArrayList<>();
        for (Cargo c : Cargo.values()) {
            ret.add(c.getDescricao());
        }
        return ret;
    }
    
    @Override
    public String toString(){
        return descricao;
    }
    
    public static Cargo fromDescricao(String descricao) {
        for (Cargo cargo : Cargo.values()) {
            if (cargo.getDescricao().equals(descricao)) {
                return cargo;
            }
        }
        return null;
    }
}
