package br.org.churcherp.churcherpbeta.dto;

import br.org.churcherp.churcherpbeta.enums.Cargo;
import br.org.churcherp.churcherpbeta.enums.Status;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

public class MembroOfMinisterioFormDto {

    private int id;
    private String nome;
    private LocalDate dtNascimento;
    private Status status;
    private Cargo cargo;
    private BooleanProperty selectedLider = new SimpleBooleanProperty(false);
    private BooleanProperty selectedParticipante = new SimpleBooleanProperty(false);

    private MembroOfMinisterioFormDto(Builder builder) {
        this.id = builder.id;
        this.nome = builder.nome;
        this.dtNascimento = builder.dtNascimento;
        this.status = builder.status;
        this.cargo = builder.cargo;
    }

    public int getIdade() {
        LocalDate dataAtual = LocalDate.now();
        return Period.between(dtNascimento, dataAtual).getYears();
    }

    public BooleanProperty selectPropertyLider() {
        return selectedLider;
    }

    public boolean isSelectedLider() {
        return selectedLider.get();
    }

    public BooleanProperty selectPropertyParticipante() {
        return selectedParticipante;
    }

    public boolean isSelectedParticipante() {
        return selectedParticipante.get();
    }

    public void setSelectedLider(boolean selected) {
        this.selectedLider.set(selected);
    }

    public void setSelectedParticipante(boolean selected) {
        this.selectedParticipante.set(selected);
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

    public LocalDate getDtNascimento() {
        return dtNascimento;
    }

    public void setDtNascimento(LocalDate dtNascimento) {
        this.dtNascimento = dtNascimento;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MembroOfMinisterioFormDto that = (MembroOfMinisterioFormDto) o;
        return id == that.id && Objects.equals(nome, that.nome) && Objects.equals(dtNascimento, that.dtNascimento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, dtNascimento);
    }

    @Override
    public String toString() {
        return "MembroOfMinisterioForm{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", dtNascimento=" + dtNascimento +
                ", status=" + status +
                ", cargo=" + cargo +
                '}';
    }

    public static class Builder {
        private int id;
        private String nome;
        private LocalDate dtNascimento;
        private Status status;
        private Cargo cargo;

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder nome(String nome) {
            this.nome = nome;
            return this;
        }

        public Builder dtNascimento(LocalDate dtNascimento) {
            this.dtNascimento = dtNascimento;
            return this;
        }

        public Builder status(Status status) {
            this.status = status;
            return this;
        }

        public Builder cargo(Cargo cargo) {
            this.cargo = cargo;
            return this;
        }

        public MembroOfMinisterioFormDto build() {
            return new MembroOfMinisterioFormDto(this);
        }
    }
}
