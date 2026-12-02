package br.org.churcherp.churcherpbeta.model;

import br.org.churcherp.churcherpbeta.enums.Cargo;
import br.org.churcherp.churcherpbeta.enums.EstadoCivil;
import br.org.churcherp.churcherpbeta.enums.Sexo;
import br.org.churcherp.churcherpbeta.enums.Status;
import br.org.churcherp.churcherpbeta.util.ConversorData;
import br.org.churcherp.churcherpbeta.util.Validador;

import jakarta.persistence.*;
import jakarta.persistence.Entity;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

@Entity
@Table(name = "membro")
public class Membro implements Comparable, Identificavel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_membro")
    private int id;

    private String nome;

    @Column(name = "data_nascimento")
    private LocalDate dtNascimento;

    @Enumerated(EnumType.STRING)
    private Sexo sexo;

    @Column(name = "is_dizimista")
    private boolean isDizimista;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_civil")
    private EstadoCivil estadoCivil;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "data_cadastro")
    private LocalDate dtCadastro;

    @Column(name = "data_entrada")
    private LocalDate dtEntrada;

    @Column(name = "is_batizado")
    private boolean isBatizado;

    @Column(name = "data_batismo")
    private LocalDate dtBatismo;

    private String telefone;
    private String email;
    private String cpf;
    private String foto;
    private String endereco;

    @Column(name = "observacoes")
    private String obs;

    @Enumerated(EnumType.STRING)
    @Column(name = "cargo_principal")
    private Cargo cargoPrincipal;

    public Membro(Builder builder) {
        this.id = builder.id;
        this.nome = builder.nome;
        this.dtNascimento = builder.dtNascimento;
        this.estadoCivil = builder.estadoCivil;
        this.sexo = builder.sexo;
        this.status = builder.status;
        this.isDizimista = builder.isDizimista;
        this.telefone = builder.telefone;
        this.email = builder.email;
        this.cpf = builder.cpf;
        this.foto = builder.foto;
        this.endereco = builder.endereco;
        this.obs = builder.obs;
        this.dtCadastro = builder.dtCadastro;
        this.dtEntrada = builder.dtEntrada;
        this.dtBatismo = builder.dtBatismo;
        this.cargoPrincipal = builder.cargoPrincipal;
    }

    public Membro() {
    }

    // GETTERS
    @Override
    public int getId() {
        return id;
    }

    public int getIdade() {
        LocalDate dataAtual = LocalDate.now();
        return Period.between(dtNascimento, dataAtual).getYears();
    }

    public boolean isBatizado() {
        return isBatizado;
    }

    public void setBatizado(boolean batizado) {
        isBatizado = batizado;
    }

    public boolean isDizimista() {
        return isDizimista;
    }

    public String getNome() {
        return nome;
    }

    public Sexo getSexo() {
        return sexo;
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

    public Status getStatus() {
        return status;
    }

    public Cargo getCargoPrincipal() {
        return cargoPrincipal;
    }

    //SETTERS
    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Erro (Membro): Id negativo");
        }
        this.id = id;
    }

    public void setDizimista(boolean dizimista) {
        this.isDizimista = dizimista;
    }

    public void setNome(String nome) {
        if (nome == null || nome == "") {
            throw new IllegalArgumentException("Erro (Membro): Nome nulo ou vazio!");
        }
        this.nome = nome;
    }

    public void setSexo(Sexo sexo) {
        if (sexo == null) {
            throw new IllegalArgumentException("Erro (Membro): Sexo nulo!");
        }
        this.sexo = sexo;
    }

    public void setTelefone(String telefone) {
        if (telefone == null || telefone == "") {
            throw new IllegalArgumentException("Erro (Membro): Telefone nulo ou vazio!");
        }
        this.telefone = telefone;
    }

    public void setEmail(String email) {
        if (email == null || email == "") {
            throw new IllegalArgumentException("Erro (Membro): E-mail nulo ou vazio!");
        }
        this.email = email;
    }

    public void setCpf(String cpf) {
        if (cpf == null || cpf == "" || !Validador.validarCpf(cpf)) {
            throw new IllegalArgumentException("Erro: Parâmetro cpf[" + cpf + "] inválido!");
        }
        this.cpf = cpf;
    }

    public void setFoto(String foto) {
        if (foto == null || foto == "") {
            throw new IllegalArgumentException("Erro (Membro): Foto nulo ou vazio!");
        }
        this.foto = foto;
    }

    public void setEndereco(String endereco) {
        if (endereco == null || endereco == "") {
            throw new IllegalArgumentException("Erro (Membro): Endereço nulo ou vazio!");
        }
        this.endereco = endereco;
    }

    public void setObs(String obs) {
        if (obs == null || obs == "") {
            throw new IllegalArgumentException("Erro (Membro): Observações nulo ou vazio!");
        }
        this.obs = obs;
    }

    public void setDtNascimento(LocalDate dtNascimento) {
        if (dtNascimento == null || dtNascimento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Erro (Membro): Data de Nascimento nula ou inválida!");
        }
        this.dtNascimento = dtNascimento;
    }

    public void setDtCadastro(LocalDate dtCadastro) {
        if (dtCadastro == null || dtCadastro.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Erro (Membro): Data de Cadastro nula ou inválida!");
        }
        this.dtCadastro = dtCadastro;
    }

    public void setDtEntrada(LocalDate dtEntrada) {
        if (dtEntrada == null || dtEntrada.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Erro (Membro): Data de Entrada nula ou inválida!");
        }
        this.dtEntrada = dtEntrada;
    }

    public void setDtBatismo(LocalDate dtBatismo) {
        if (dtBatismo == null || dtBatismo.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Erro (Membro): Data de Batismo nula ou inválida!");
        }
        this.dtBatismo = dtBatismo;
    }

    public void setEstadoCivil(EstadoCivil estadoCivil) {
        if (estadoCivil == null) {
            throw new IllegalArgumentException("Erro (Membro): Estado Civil nulo!");
        }
        this.estadoCivil = estadoCivil;
    }

    public void setStatus(Status status) {
        if (status == null) {
            throw new IllegalArgumentException("Erro (Membro): Status de Membro nulo!");
        }
        this.status = status;
    }

    public void setCargoPrincipal(Cargo cargoPrincipal) {
        if (cargoPrincipal == null) {
            throw new IllegalArgumentException("Erro (Membro): Cargo nulo!");
        }
        this.cargoPrincipal = cargoPrincipal;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 43 * hash + this.id;
        hash = 43 * hash + Objects.hashCode(this.nome);
        hash = 43 * hash + Objects.hashCode(this.dtNascimento);
        return hash;
    }

    /**
     * Cpf não é obrigatório. É validado apenas quando existe em ambos objetos.
     * Nome é validado desconsiderando maiúsculas e minúsculas.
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
        final Membro other = (Membro) obj;
        if (this.id != other.id) {
            return false;
        }
        if (!Objects.equals(this.nome.toLowerCase(), other.nome.toLowerCase())) {
            return false;
        }
        if (this.cpf != null && other.cpf != null) {
            if (!Objects.equals(this.cpf, other.cpf)) {
                return false;
            }
        }
        return Objects.equals(this.dtNascimento, other.dtNascimento);
    }

    @Override
    public String toString() {
        return "Membro{" + "id=" + id + ", dizimista=" + isDizimista + ", nome="
                + nome + ", telefone=" + telefone + ", email=" + email + ", cpf="
                + cpf + ", foto=" + foto + ", endereco=" + endereco + ", obs="
                + obs + ", dtNascimento=" + dtNascimento + ", dtCadastro=" + dtCadastro
                + ", dtEntrada=" + dtEntrada + ", dtBatismo=" + dtBatismo
                + ", estadoCivil=" + estadoCivil + ", sexo=" + sexo + ", status="
                + status + ", cargo=" + cargoPrincipal + '}';
    }

    @Override
    public int compareTo(Object o) {
        if (o != null && o instanceof Membro) {
            Membro m = (Membro) o;
            return nome.compareToIgnoreCase(m.getNome());
        }
        throw new IllegalArgumentException("Erro (Membro): Objeto nulo ou não é instancia de Membro (compareTo)");
    }

    public static class Builder {
        private int id;
        private String nome;
        private LocalDate dtNascimento;
        private Sexo sexo;
        private boolean isDizimista;
        private EstadoCivil estadoCivil;
        private Status status;
        private LocalDate dtCadastro;
        private LocalDate dtEntrada;
        private boolean isBatizado;
        private LocalDate dtBatismo;
        private String telefone;
        private String email;
        private String cpf;
        private String foto;
        private String endereco;
        private String obs;
        private Cargo cargoPrincipal;

        public Membro.Builder id(int id) {
            this.id = id;
            return this;
        }

        public Membro.Builder dizimista(boolean dizimista) {
            this.isDizimista = dizimista;
            return this;
        }

        public Membro.Builder batizado(boolean batizado) {
            this.isBatizado = batizado;
            return this;
        }

        public Membro.Builder nome(String nome) {
            this.nome = nome;
            return this;
        }

        public Membro.Builder telefone(String telefone) {
            this.telefone = telefone;
            return this;
        }

        public Membro.Builder email(String email) {
            this.email = email;
            return this;
        }

        public Membro.Builder cpf(String cpf) {
            this.cpf = cpf;
            return this;
        }

        public Membro.Builder foto(String foto) {
            this.foto = foto;
            return this;
        }

        public Membro.Builder endereco(String endereco) {
            this.endereco = endereco;
            return this;
        }

        public Membro.Builder obs(String obs) {
            this.obs = obs;
            return this;
        }

        public Membro.Builder dtNascimento(LocalDate dtNascimento) {
            this.dtNascimento = dtNascimento;
            return this;
        }

        public Membro.Builder dtCadastro(LocalDate dtCadastro) {
            this.dtCadastro = dtCadastro;
            return this;
        }

        public Membro.Builder dtEntrada(LocalDate dtEntrada) {
            this.dtEntrada = dtEntrada;
            return this;
        }

        public Membro.Builder dtBatismo(LocalDate dtBatismo) {
            this.dtBatismo = dtBatismo;
            return this;
        }

        public Membro.Builder estadoCivil(EstadoCivil estadoCivil) {
            this.estadoCivil = estadoCivil;
            return this;
        }

        public Membro.Builder sexo(Sexo sexo) {
            this.sexo = sexo;
            return this;
        }

        public Membro.Builder status(Status status) {
            this.status = status;
            return this;
        }

        public Membro.Builder cargoPrincipal(Cargo cargo) {
            this.cargoPrincipal = cargo;
            return this;
        }

        public Membro build() throws IllegalArgumentException {
            validarDados();
            return new Membro(this);
        }

        private void validarDados() {
            if (this.id < 0) throw new IllegalArgumentException("Erro: parâmetro id ["+this.id+"] inválido.");

            if (!Validador.validarNomePessoa(this.nome)) throw new IllegalArgumentException("Erro: parâmetro nome ["+this.nome+"] inválido.");

            if(!Validador.validarDataString(ConversorData.converterLocalDate(this.dtNascimento))){
                throw new IllegalArgumentException("Erro: parâmetro data de nascimento ["+this.dtNascimento+"] inválido.");
            }

            if (this.sexo == null) throw new IllegalArgumentException("Erro: parâmetro sexo ["+this.sexo+"] inválido.");

            if (this.estadoCivil == null) throw new IllegalArgumentException("Erro: parâmetro estado civil ["+this.estadoCivil+"] inválido.");

            if (this.status == null) throw new IllegalArgumentException("Erro: parâmetro status ["+this.status+"] inválido.");

            if (!Validador.validarDataLocalDate(this.dtCadastro)) throw new IllegalArgumentException("Erro: parâmetro data de cadastro ["+this.dtCadastro+"] inválido.");

//            if (!Validador.validarDataLocalDate(this.dtEntrada)) throw new IllegalArgumentException("Erro: parâmetro data de entrada ["+this.dtEntrada+"] inválido.");

            if (this.cargoPrincipal == null) throw new IllegalArgumentException("Erro: parâmetro cargo principal ["+this.cargoPrincipal+"] inválido.");
        }
    }
}
