package br.org.churcherp.churcherpbeta.dto;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;

public class MinisterioDto {

    private int id;
    private String nome;
    private HashSet<MembroDto> lideres;
    private LocalDate dtCriacao;
    private LocalDate dtCadastro;
    private HashSet<MembroDto> participantes;
    private String observacoes;

    public MinisterioDto(Builder builder) {
        this.id = builder.id;
        this.nome = builder.nome;
        this.lideres = builder.lideres;
        this.dtCriacao = builder.dtCriacao;
        this.dtCadastro = builder.dtCadastro;
        this.participantes = builder.membros;
        this.observacoes = builder.observacoes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public HashSet<MembroDto> getLideres() {
        return lideres;
    }

    public void setLideres(HashSet<MembroDto> lideres) {
        this.lideres = lideres;
    }

    public LocalDate getDtCriacao() {
        return dtCriacao;
    }

    public void setDtCriacao(LocalDate dtCriacao) {
        this.dtCriacao = dtCriacao;
    }

    public LocalDate getDtCadastro() {
        return dtCadastro;
    }

    public void setDtCadastro(LocalDate dtCadastro) {
        this.dtCadastro = dtCadastro;
    }

    public HashSet<MembroDto> getParticipantes() {
        return participantes;
    }

    public void setParticipantes(HashSet<MembroDto> participantes) {
        this.participantes = participantes;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MinisterioDto that = (MinisterioDto) o;
        return id == that.id && Objects.equals(nome, that.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome);
    }

    @Override
    public String toString() {
        return "MinisterioDto{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", lideres=" + lideres +
                ", dtCriacao=" + dtCriacao +
                ", dtCadastro=" + dtCadastro +
                ", membros=" + participantes +
                ", observacoes='" + observacoes + '\'' +
                '}';
    }

    public static class Builder {
        private int id;
        private String nome;
        private HashSet<MembroDto> lideres;
        private LocalDate dtCriacao;
        private LocalDate dtCadastro;
        private HashSet<MembroDto> membros;
        private String observacoes;

        public Builder() {
        }

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder nome(String nome) {
            this.nome = nome;
            return this;
        }

        public Builder lideres(HashSet<MembroDto> lideres) {
            this.lideres = lideres;
            return this;
        }

        public Builder dtCriacao(LocalDate dtCriacao) {
            this.dtCriacao = dtCriacao;
            return this;
        }

        public Builder dtCadastro(LocalDate dtCadastro) {
            this.dtCadastro = dtCadastro;
            return this;
        }

        public Builder participantes(HashSet<MembroDto> membros) {
            this.membros = membros;
            return this;
        }

        public Builder observacoes(String observacoes) {
            this.observacoes = observacoes;
            return this;
        }

        public MinisterioDto build() {
            return new MinisterioDto(this);
        }
    }
}
