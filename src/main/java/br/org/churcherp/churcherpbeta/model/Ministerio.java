package br.org.churcherp.churcherpbeta.model;

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "ministerio")
public class Ministerio implements Comparable, Identificavel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ministerio")
    private int id;

    private String nome;

    @Column(name = "data_criacao")
    private LocalDate dtCriacao;

    @Column(name = "data_cadastro")
    private LocalDate dtCadastro; //Colocada pelo DAO na inserção

    private String observacoes;

    public Ministerio(){
    }

    private Ministerio(Builder builder) {
        this.id = builder.id;
        this.nome = builder.nome;
        this.dtCriacao = builder.dtCriacao;
        this.dtCadastro = builder.dtCadastro;
        this.observacoes = builder.observacoes;
    }

    //GETTERS
    @Override
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDtCriacao() {
        return dtCriacao;
    }

    public LocalDate getDtCadastro() {
        return dtCadastro;
    }

    public String getObservacoes() {
        return observacoes;
    }

    //SETTERS
    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Erro (Membro): Id negativo");
        }
        this.id = id;
    }

    public void setNome(String nome) {
        if (nome == null || nome == "") {
            throw new IllegalArgumentException("Erro (Ministerio): Nome nulo ou vazio!");
        }
        this.nome = nome;
    }

    public void setDtCriacao(LocalDate dtCriacao) {
        if (dtCriacao == null || dtCriacao.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Erro (Ministerio): Data de criação nula ou inválida!");
        }
        this.dtCriacao = dtCriacao;
    }

    public void setDtCadastro(LocalDate dtCadastro) {
        if (dtCadastro == null || dtCadastro.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Erro (Ministerio): Data de Cadastro nula ou inválida!");
        }
        this.dtCadastro = dtCadastro;
    }

    public void setObservacoes (String obs) {
        if (obs == null){
            throw new IllegalArgumentException("Erro (Ministerio): Observacao nula!");
        }
        this.observacoes = obs;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 29 * hash + this.id;
        hash = 29 * hash + Objects.hashCode(this.nome);
        return hash;
    }

    /**
     * A validação do nome desconsidera maiúsculas de minúsculas.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Ministerio other = (Ministerio) obj;
        if (this.id != other.id) {
            return false;
        }
        return Objects.equals(this.nome.toLowerCase(), other.nome.toLowerCase());
    }

    @Override
    public String toString() {
        return "Ministerio{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", dtCriacao=" + dtCriacao +
                ", dtCadastro=" + dtCadastro +
                ", observacoes='" + observacoes + '\'' +
                '}';
    }

    @Override
    public int compareTo(Object o) {
        if (o != null && o instanceof Ministerio) {
            Ministerio m = (Ministerio) o;
            return this.nome.compareToIgnoreCase(m.getNome());
        }

        throw new IllegalArgumentException("Erro (Ministério): Objeto nulo ou não é instancia de Ministério (compareTo)");
    }

    public static class Builder {
        private int id;
        private String nome;
        private LocalDate dtCriacao;
        private LocalDate dtCadastro;
        private String observacoes;

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder nome(String nome) {
            if (nome == null || nome.isBlank()) {
                throw new NullPointerException("Erro (Ministerio): parametro no builder não pode ser nulo ou vazio.");
            }
            this.nome = nome;
            return this;
        }

        public Builder dtCriacao(LocalDate dtCriacao) {
            if (dtCriacao == null) {
                throw new NullPointerException("Erro (Ministerio): parametro no builder não pode ser nulo ou vazio.");
            }
            this.dtCriacao = dtCriacao;
            return this;
        }

        public Builder dtCadastro(LocalDate dtCadastro) {
            if (dtCadastro == null) {
                throw new NullPointerException("Erro (Ministerio): parametro no builder não pode ser nulo ou vazio.");
            }
            this.dtCadastro = dtCadastro;
            return this;
        }

        public Builder observacoes(String observacoes) {
            if (observacoes == null || observacoes.isBlank()) {
                throw new NullPointerException("Erro (Ministerio): parametro no builder não pode ser nulo ou vazio.");
            }
            this.observacoes = observacoes;
            return this;
        }

        public Ministerio build() throws IllegalArgumentException, NullPointerException{
            validarDados();
            return new Ministerio(this);
        }

        private void validarDados(){
            Objects.requireNonNull(nome);
            Objects.requireNonNull(dtCriacao);

            if(dtCriacao.isAfter(LocalDate.now())){
                throw new IllegalArgumentException("Erro (Ministerio): parametro do builder data de criação não é válida.");
            }
        }
    }
}
