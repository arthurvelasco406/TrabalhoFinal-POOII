package br.org.churcherp.churcherpbeta.model;

import br.org.churcherp.churcherpbeta.enums.Cargo;
import jakarta.persistence.*;
import jakarta.persistence.Entity;
import java.time.LocalDate;

@Entity
@Table(name = "rel_membro_ministerio")
public class MembroMinisterio implements Identificavel{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rel_membro_ministerio")
    private int id;

    @ManyToOne
    @JoinColumn(name = "id_membro")
    private Membro membro;

    @ManyToOne
    @JoinColumn(name = "id_ministerio")
    private Ministerio ministerio;

    @Enumerated(EnumType.STRING)
    @Column(name = "cargo")
    private Cargo funcao;

    @Column(name = "data_cadastro")
    private LocalDate dtCadastro;

    public MembroMinisterio() {
    }

    public MembroMinisterio(Membro membro, Ministerio ministerio, Cargo funcao, LocalDate dtCadastro) {
        this.membro = membro;
        this.ministerio = ministerio;
        this.funcao = funcao;
        this.dtCadastro = dtCadastro;
    }

    @Override
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Membro getMembro() {
        return membro;
    }

    public void setMembro(Membro membro) {
        this.membro = membro;
    }

    public Ministerio getMinisterio() {
        return ministerio;
    }

    public void setMinisterio(Ministerio ministerio) {
        this.ministerio = ministerio;
    }

    public Cargo getFuncao() {
        return funcao;
    }

    public void setFuncao(Cargo funcao) {
        this.funcao = funcao;
    }

    public LocalDate getDtCadastro() {
        return dtCadastro;
    }

    public void setDtCadastro(LocalDate dtCadastro) {
        this.dtCadastro = dtCadastro;
    }
}
