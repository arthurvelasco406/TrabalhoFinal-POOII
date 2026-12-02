package br.org.churcherp.churcherpbeta.enums;

import java.util.ArrayList;

public enum Url {
    INICIO("Inicio"),

    //Secretaria
    MEMBROS("secretaria/Membros"),
    MINISTERIOS("secretaria/Ministerios"),
    CADASTRO_MEMBRO("secretaria/CadastroMembro"),
    CADASTRO_MINISTERIO("secretaria/CadastroMinisterio"),
    EDITAR_MEMBRO("secretaria/EditarMembro"),
    EDITAR_MINISTERIO("secretaria/EditarMinisterio"),

    //Ensino
    LISTAS_CHAMADA("ensino/ListasChamada"),
    CADASTRAR_CHAMADA("ensino/CadastroListaChamada"),
    NOVA_CHAMADA("ensino/NovaChamada"),
    EDITAR_LISTA_CHAMADA("ensino/EditarListaChamada");

    private String descricao;

    private Url(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public static ArrayList<String> getValores() {
        ArrayList<String> ret = new ArrayList<>();
        for (Url c : Url.values()) {
            ret.add(c.getDescricao());
        }
        return ret;
    }

    @Override
    public String toString() {
        return descricao;
    }

    public static Url fromDescricao(String descricao) {
        for (Url cargo : Url.values()) {
            if (cargo.getDescricao().equals(descricao)) {
                return cargo;
            }
        }
        return null;
    }
}
