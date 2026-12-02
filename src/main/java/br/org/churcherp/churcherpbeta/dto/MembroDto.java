package br.org.churcherp.churcherpbeta.dto;

import br.org.churcherp.churcherpbeta.enums.Cargo;
import br.org.churcherp.churcherpbeta.enums.EstadoCivil;
import br.org.churcherp.churcherpbeta.enums.Sexo;
import br.org.churcherp.churcherpbeta.enums.Status;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

public class MembroDto implements Comparable{
    private int id;
    private boolean dizimista;
    private String nome;
    private String telefone;
    private String email;
    private String cpf;
    private String foto;
    private String endereco;
    private String obs;
    private LocalDate dtNascimento;
    private LocalDate dtCadastro;
    private LocalDate dtEntrada;
    private LocalDate dtBatismo;
    private EstadoCivil estadoCivil;
    private Sexo sexo;
    private Status status;
    private Cargo cargo;

    private BooleanProperty selectedLider = new SimpleBooleanProperty(false);
    private BooleanProperty selectedParticipante = new SimpleBooleanProperty(false);
    private BooleanProperty selectedAusente = new SimpleBooleanProperty(false);

    private MembroDto(Builder builder) {
        this.id = builder.id;
        this.dizimista = builder.dizimista;
        this.nome = builder.nome;
        this.telefone = builder.telefone;
        this.email = builder.email;
        this.cpf = builder.cpf;
        this.foto = builder.foto;
        this.endereco = builder.endereco;
        this.obs = builder.obs;
        this.dtNascimento = builder.dtNascimento;
        this.dtCadastro = builder.dtCadastro;
        this.dtEntrada = builder.dtEntrada;
        this.dtBatismo = builder.dtBatismo;
        this.estadoCivil = builder.estadoCivil;
        this.sexo = builder.sexo;
        this.status = builder.status;
        this.cargo = builder.cargo;
    }

    public int getIdade(){
        LocalDate dataAtual = LocalDate.now();
        return Period.between(dtNascimento, dataAtual).getYears();
    }

    public int getId() {
        return id;
    }

    public boolean isDizimista() {
        return dizimista;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public String getCpf() {
        return cpf;
    }

    public String getFoto() {
        return foto;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getObs() {
        return obs;
    }

    public LocalDate getDtNascimento() {
        return dtNascimento;
    }

    public LocalDate getDtCadastro() {
        return dtCadastro;
    }

    public LocalDate getDtEntrada() {
        return dtEntrada;
    }

    public LocalDate getDtBatismo() {
        return dtBatismo;
    }

    public EstadoCivil getEstadoCivil() {
        return estadoCivil;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public Status getStatus() {
        return status;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public BooleanProperty selectPropertyAusente() {
        return selectedAusente;
    }

    public BooleanProperty selectPropertyLider() {
        return selectedLider;
    }

    public boolean isSelectedAusente() {
        return selectedAusente.get();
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

    //SETTERS
    public void setId(int id) {
        this.id = id;
    }

    public void setDizimista(boolean dizimista) {
        this.dizimista = dizimista;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setObs(String obs) {
        this.obs = obs;
    }

    public void setDtNascimento(LocalDate dtNascimento) {
        this.dtNascimento = dtNascimento;
    }

    public void setDtCadastro(LocalDate dtCadastro) {
        this.dtCadastro = dtCadastro;
    }

    public void setDtEntrada(LocalDate dtEntrada) {
        this.dtEntrada = dtEntrada;
    }

    public void setDtBatismo(LocalDate dtBatismo) {
        this.dtBatismo = dtBatismo;
    }

    public void setEstadoCivil(EstadoCivil estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public void setSelectedAusente(boolean selected) {
        this.selectedAusente.set(selected);
    }

    public void setSelectedLider(boolean selected) {
        this.selectedLider.set(selected);
    }

    public void setSelectedParticipante(boolean selected) {
        this.selectedParticipante.set(selected);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MembroDto membroDto = (MembroDto) o;
        return id == membroDto.id && Objects.equals(nome, membroDto.nome) && Objects.equals(cpf, membroDto.cpf) && Objects.equals(dtNascimento, membroDto.dtNascimento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, cpf, dtNascimento);
    }

    @Override
    public String toString() {
        return "MembroDto{" +
                "id=" + id +
                ", dizimista=" + dizimista +
                ", nome='" + nome + '\'' +
                ", telefone='" + telefone + '\'' +
                ", email='" + email + '\'' +
                ", cpf='" + cpf + '\'' +
                ", foto='" + foto + '\'' +
                ", endereco='" + endereco + '\'' +
                ", obs='" + obs + '\'' +
                ", dtNascimento=" + dtNascimento +
                ", dtCadastro=" + dtCadastro +
                ", dtEntrada=" + dtEntrada +
                ", dtBatismo=" + dtBatismo +
                ", estadoCivil=" + estadoCivil +
                ", sexo=" + sexo +
                ", status=" + status +
                ", cargo=" + cargo +
                ", selectedLider=" + selectedLider +
                ", selectedParticipante=" + selectedParticipante +
                ", selectedAusente=" + selectedAusente +
                '}';
    }

    @Override
    public int compareTo(Object o) {
        if (o != null && o instanceof MembroDto) {
            MembroDto m = (MembroDto) o;
            return nome.compareToIgnoreCase(m.getNome());
        }
        throw new IllegalArgumentException("Erro (MembroDto.compareTo): Objeto nulo ou não é instancia de MembroDto.");
    }

    public static class Builder {
        private int id;
        private boolean dizimista;
        private String nome;
        private String telefone;
        private String email;
        private String cpf;
        private String foto;
        private String endereco;
        private String obs;
        private LocalDate dtNascimento;
        private LocalDate dtCadastro;
        private LocalDate dtEntrada;
        private LocalDate dtBatismo;
        private EstadoCivil estadoCivil;
        private Sexo sexo;
        private Status status;
        private Cargo cargo;

        public Builder(){}

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder dizimista(boolean dizimista) {
            this.dizimista = dizimista;
            return this;
        }

        public Builder nome(String nome) {
            this.nome = nome;
            return this;
        }

        public Builder telefone(String telefone) {
            this.telefone = telefone;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder cpf(String cpf) {
            this.cpf = cpf;
            return this;
        }

        public Builder foto(String foto) {
            this.foto = foto;
            return this;
        }

        public Builder endereco(String endereco) {
            this.endereco = endereco;
            return this;
        }

        public Builder obs(String obs) {
            this.obs = obs;
            return this;
        }

        public Builder dtNascimento(LocalDate dtNascimento) {
            this.dtNascimento = dtNascimento;
            return this;
        }

        public Builder dtCadastro(LocalDate dtCadastro) {
            this.dtCadastro = dtCadastro;
            return this;
        }

        public Builder dtEntrada(LocalDate dtEntrada) {
            this.dtEntrada = dtEntrada;
            return this;
        }

        public Builder dtBatismo(LocalDate dtBatismo) {
            this.dtBatismo = dtBatismo;
            return this;
        }

        public Builder estadoCivil(EstadoCivil estadoCivil) {
            this.estadoCivil = estadoCivil;
            return this;
        }

        public Builder sexo(Sexo sexo) {
            this.sexo = sexo;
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

        public MembroDto build() {
            return new MembroDto(this);
        }
    }

}
