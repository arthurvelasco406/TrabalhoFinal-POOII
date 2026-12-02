package br.org.churcherp.churcherpbeta.controller.template;

import br.org.churcherp.churcherpbeta.Router;
import br.org.churcherp.churcherpbeta.dto.MembroDto;
import br.org.churcherp.churcherpbeta.enums.*;
import br.org.churcherp.churcherpbeta.util.ConversorData;
import br.org.churcherp.churcherpbeta.util.GeradorAlert;
import br.org.churcherp.churcherpbeta.util.TrocadorEstilo;
import br.org.churcherp.churcherpbeta.util.Validador;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

import java.util.ArrayList;
import java.util.Optional;

public abstract class MembroFormTemplate extends FormTemplate<MembroDto> {
    private int idMembroDto = 0;

    @FXML
    protected AnchorPane membroFormComponent;

    @FXML
    protected ComboBox<String> cboxCargo, cboxEstadoCivil, cboxSituacao, cboxMinisterio;

    @FXML
    protected RadioButton radioSexoM, radioSexoF, radioDizimoNao, radioDizimoSim;

    @FXML
    protected TextArea txtObservacoes;

    @FXML
    protected TextField txtNome, txtTelefone, txtCpf, txtDataBatismo, txtDataEntrada, txtDataNascimento, txtEmail, txtEndereco;

    protected void initializeComponents(){
        this.cboxEstadoCivil = (ComboBox<String>) membroFormComponent.lookup("#cboxEstadoCivil");
        this.cboxSituacao = (ComboBox<String>) membroFormComponent.lookup("#cboxSituacao");
        this.cboxCargo = (ComboBox<String>) membroFormComponent.lookup("#cboxCargo");
        this.txtNome = (TextField) membroFormComponent.lookup("#txtNome");
        this.txtTelefone = (TextField) membroFormComponent.lookup("#txtTelefone");
        this.txtCpf = (TextField) membroFormComponent.lookup("#txtCpf");
        this.txtDataBatismo = (TextField) membroFormComponent.lookup("#txtDataBatismo");
        this.txtDataEntrada = (TextField) membroFormComponent.lookup("#txtDataEntrada");
        this.txtDataNascimento = (TextField) membroFormComponent.lookup("#txtDataNascimento");
        this.txtEmail = (TextField) membroFormComponent.lookup("#txtEmail");
        this.txtEndereco = (TextField) membroFormComponent.lookup("#txtEndereco");
        this.txtObservacoes = (TextArea) membroFormComponent.lookup("#txtObservacoes");
        this.radioSexoM = (RadioButton) membroFormComponent.lookup("#radioSexoM");
        this.radioSexoF = (RadioButton) membroFormComponent.lookup("#radioSexoF");
        this.radioDizimoSim = (RadioButton) membroFormComponent.lookup("#radioDizimoSim");
        this.radioDizimoNao = (RadioButton) membroFormComponent.lookup("#radioDizimoNao");

        ObservableList<String> obsListEstadoCivil = FXCollections.observableArrayList(EstadoCivil.getValores());
        ObservableList<String> obsListSituacao = FXCollections.observableArrayList(Status.getValores());
        ObservableList<String> obsListCargo = FXCollections.observableArrayList(Cargo.getValores());
        cboxEstadoCivil.setItems(obsListEstadoCivil);
        cboxSituacao.setItems(obsListSituacao);
        cboxCargo.setItems(obsListCargo);
        cboxCargo.getSelectionModel().selectFirst();
    }

    @Override
    protected boolean validarDados() {
        resetStyleCampos();
        boolean isValido = true;
        ArrayList<Node> camposInvalidos = new ArrayList<>();

        //Obrigatórios
        String eCivil = cboxEstadoCivil.getSelectionModel().getSelectedItem();
        String status = cboxSituacao.getSelectionModel().getSelectedItem();
        //Opcionais
        String telefone = txtTelefone.getText();
        String email = txtEmail.getText();
        String cpf = txtCpf.getText();
        String dtEntradaString = txtDataEntrada.getText();
        String dtBatismoString = txtDataBatismo.getText();

        //Obrigatorios
        if (!(Validador.validarNomePessoa(txtNome.getText()))) {
            camposInvalidos.add(txtNome);
            isValido = false;
        }

        if (!(Validador.validarDataString(txtDataNascimento.getText()))) {
            camposInvalidos.add(txtDataNascimento);
            isValido = false;
        }

        if (eCivil == null) {
            camposInvalidos.add(cboxEstadoCivil);
            isValido = false;
        }

        if (status == null) {
            camposInvalidos.add(cboxSituacao);
            isValido = false;
        }

        //Opcionais
        if (!telefone.isEmpty() && !Validador.validarTelefone(telefone)) {
            camposInvalidos.add(txtTelefone);
            isValido = false;
        }

        if (!email.isEmpty() && !Validador.validarEmail(email)) {
            camposInvalidos.add(txtEmail);
            isValido = false;
        }

        if (!cpf.isEmpty() && !Validador.validarCpf(cpf)) {
            camposInvalidos.add(txtCpf);
            isValido = false;
        }

        if (!dtEntradaString.isEmpty() && ConversorData.converterData(dtEntradaString) == null) {
            camposInvalidos.add(txtDataEntrada);
            isValido = false;
        }

        if (!dtBatismoString.isEmpty() && ConversorData.converterData(txtDataBatismo.getText()) == null) {
            camposInvalidos.add(txtDataBatismo);
            isValido = false;
        }

        if (!isValido) {
            TrocadorEstilo.putRedBorderOnElementsList(camposInvalidos);
            GeradorAlert.alertCampoPreenchidoErrado();
        }

        return isValido;
    }

    private void resetStyleCampos() {
        ArrayList list = new ArrayList<>(membroFormComponent.lookupAll(".formInput"));
        TrocadorEstilo.resetStyleOnElementsList(list);
    }

    @Override
    protected Optional<MembroDto> gerarDto() {
        MembroDto.Builder builder = new MembroDto.Builder();

        builder.id(idMembroDto);

        //Obrigatórios
        builder.nome(txtNome.getText())
                .dtNascimento(ConversorData.converterData(txtDataNascimento.getText()))
                .estadoCivil(EstadoCivil.fromDescricao(cboxEstadoCivil.getSelectionModel().getSelectedItem()))
                .status(Status.fromDescricao(cboxSituacao.getSelectionModel().getSelectedItem()));
        builder = radioSexoF.isSelected() ? builder.sexo(Sexo.FEMININO) : builder.sexo(Sexo.MASCULINO);

        //Opcionais
        if (!txtTelefone.getText().isEmpty()) {
            builder.telefone(txtTelefone.getText());
        }
        if (!txtEndereco.getText().isEmpty()) {
            builder.endereco(txtEndereco.getText());
        }
        if (!txtEmail.getText().isEmpty()) {
            builder.email(txtEmail.getText());
        }
        if (!txtCpf.getText().isEmpty()) {
            builder.cpf(txtCpf.getText());
        }
        if (!txtDataEntrada.getText().isEmpty()) {
            builder.dtEntrada(ConversorData.converterData(txtDataEntrada.getText()));
        }
        if (!txtDataBatismo.getText().isEmpty()) {
            builder.dtBatismo(ConversorData.converterData(txtDataBatismo.getText()));
        }
        if (cboxCargo.getSelectionModel().getSelectedItem() != null) {
            builder.cargo(Cargo.fromDescricao(cboxCargo.getSelectionModel().getSelectedItem()));
        }
        if (!txtObservacoes.getText().isEmpty()) {
            builder.obs(txtObservacoes.getText());
        }

        builder = radioDizimoSim.isSelected() ? builder.dizimista(true) : builder.dizimista(false);

        return Optional.of(builder.build());
    }

    @Override
    protected void informarSucesso() {
        GeradorAlert.alertSucesso();
    }

    @Override
    protected void redirecionarPagina() {
        Router.navegar(Url.MEMBROS);
    }

    @Override
    protected void informarFalha() {
        Alert alert = new Alert(Alert.AlertType.ERROR, "Erro ao tentar salvar membro. Tente novamente.", ButtonType.OK);
        alert.show();
    }

    @Override
    protected void informarErroSistema() {
        GeradorAlert.alertErroDeSistema();
    }

    /**
     * Informa o id do membro em gerarDto().
     * Quando a ação de service não for para adicionar novo registro, deve ser informado o id por essa função.
    */
    protected void setIdToEditMembro(int id){
        if (id > 0){
            idMembroDto = id;
        }
    }
}
