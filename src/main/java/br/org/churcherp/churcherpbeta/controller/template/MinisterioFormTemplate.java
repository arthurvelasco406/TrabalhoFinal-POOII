package br.org.churcherp.churcherpbeta.controller.template;

import br.org.churcherp.churcherpbeta.Router;
import br.org.churcherp.churcherpbeta.controller.util.AlterTableView;
import br.org.churcherp.churcherpbeta.dto.MembroDto;
import br.org.churcherp.churcherpbeta.dto.MinisterioDto;
import br.org.churcherp.churcherpbeta.enums.Url;
import br.org.churcherp.churcherpbeta.util.ConversorData;
import br.org.churcherp.churcherpbeta.util.GeradorAlert;
import br.org.churcherp.churcherpbeta.util.TrocadorEstilo;
import br.org.churcherp.churcherpbeta.util.Validador;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import java.time.LocalDate;
import java.util.*;

public abstract class MinisterioFormTemplate extends FormTemplate<MinisterioDto> {

    private Comparator<MembroDto> comparatorByNome = new Comparator<>() {
        @Override
        public int compare(MembroDto o1, MembroDto o2) {
            return o1.getNome().compareToIgnoreCase(o2.getNome());
        }
    };

    private int idMinisterioDto = 0;

    @FXML
    protected AnchorPane ministerioFormComponent;

    @FXML
    protected TextField txtDataCriacao, txtFilterLider, txtFilterParticipante, txtNome;

    @FXML
    protected TableView<MembroDto> tableLider, tableParticipantes;

    @FXML
    protected TableColumn<MembroDto, Boolean> colSelectLider, colSelectParticipante;

    @FXML
    protected TableColumn<MembroDto, String> colLider, colMembros, colIdade;

    @FXML
    protected Button btnBuscarLider, btnBuscarParticipante;


    //----- ABSTRACT METHODS
    protected abstract ArrayList<MembroDto> getListMembroDto();
    //-----

    protected void initializeComponents() {
        this.txtDataCriacao = (TextField) ministerioFormComponent.lookup("#txtDataCriacao");
        this.txtNome = (TextField) ministerioFormComponent.lookup("#txtNome");
        this.txtFilterLider = (TextField) ministerioFormComponent.lookup("#txtFilterLider");
        this.txtFilterParticipante = (TextField) ministerioFormComponent.lookup("#txtFilterParticipante");
        this.btnBuscarLider = (Button) ministerioFormComponent.lookup("#btnBuscarLider");
        this.btnBuscarParticipante = (Button) ministerioFormComponent.lookup("#btnBuscarParticipante");
        this.tableLider = (TableView<MembroDto>) ministerioFormComponent.lookup("#tableLider");
        this.tableParticipantes = (TableView<MembroDto>) ministerioFormComponent.lookup("#tableParticipantes");
        this.colLider = (TableColumn<MembroDto, String>) tableLider.getColumns().stream()
                .filter(c -> "colLider".equals(c.getId()))
                .findFirst().get();
        this.colSelectLider = (TableColumn<MembroDto, Boolean>) tableLider.getColumns().stream()
                .filter(c -> "colSelectLider".equals(c.getId()))
                .findFirst().get();
        this.colMembros = (TableColumn<MembroDto, String>) tableParticipantes.getColumns().stream()
                .filter(c -> "colMembros".equals(c.getId()))
                .findFirst().get();
        this.colIdade = (TableColumn<MembroDto, String>) tableParticipantes.getColumns().stream()
                .filter(c -> "colIdade".equals(c.getId()))
                .findFirst().get();
        this.colSelectParticipante = (TableColumn<MembroDto, Boolean>) tableParticipantes.getColumns().stream()
                .filter(c -> "colSelectParticipante".equals(c.getId()))
                .findFirst().get();

        //Lideres
        colLider.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colSelectLider.setCellValueFactory(cellData -> cellData.getValue().selectPropertyLider());
        colSelectLider.setCellFactory(CheckBoxTableCell.forTableColumn(colSelectLider));
        //Participantes
        colMembros.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colIdade.setCellValueFactory(new PropertyValueFactory<>("idade"));
        colSelectParticipante.setCellValueFactory(cellData -> cellData.getValue().selectPropertyParticipante());
        colSelectParticipante.setCellFactory(CheckBoxTableCell.forTableColumn(colSelectParticipante));
        AlterTableView.setTable(tableLider, getListMembroDto(), comparatorByNome);
        AlterTableView.setTable(tableParticipantes, getListMembroDto(), comparatorByNome);

        configEvents();
    }

    @Override
    protected boolean validarDados() {
        boolean nomeValido = txtNome.getText().matches("^[a-zA-ZÀ-ÿ\\s']+$");
        boolean dtCriacaoValida = Validador.validarDataString(txtDataCriacao.getText());
        boolean temLider = false;
        boolean temParticipante = false;

        for (MembroDto m : getListMembroDto()) {
            if (!(temLider && temParticipante)) {
                if (m.isSelectedLider()) temLider = true;
                else if (m.isSelectedParticipante()) temParticipante = true;
            } else break;
        }

        if (nomeValido && dtCriacaoValida && temLider && temParticipante) {
            return true;
        }

        if (!nomeValido) TrocadorEstilo.putRedBorder(txtNome);

        if (!dtCriacaoValida) TrocadorEstilo.putRedBorder(txtDataCriacao);

        GeradorAlert.alertCampoPreenchidoErrado();
        return false;
    }

    @Override
    protected Optional<MinisterioDto> gerarDto() {
        String nome = txtNome.getText();
        LocalDate dtCriacao = ConversorData.converterData(txtDataCriacao.getText());

        HashSet<MembroDto> lideresSet = new HashSet<>();
        HashSet<MembroDto> participantesSet = new HashSet<>();

        for (MembroDto m : getListMembroDto()) {
            if (m.isSelectedLider()) {
                lideresSet.add(m);
            } else if (m.isSelectedParticipante()) {
                participantesSet.add(m);
            }
        }

        try {
            MinisterioDto.Builder builder = new MinisterioDto.Builder();
            builder.nome(nome)
                    .lideres(lideresSet)
                    .dtCriacao(dtCriacao)
                    .participantes(participantesSet)
                    .dtCadastro(LocalDate.now());

            builder.id(idMinisterioDto);

            return Optional.of(builder.build());

        } catch (Exception e) {
            GeradorAlert.alertErroDeSistema();
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    protected void informarSucesso() {
        GeradorAlert.alertSucesso();
    }

    @Override
    protected void redirecionarPagina() {
        Router.navegar(Url.MINISTERIOS);
    }

    @Override
    protected void informarFalha() {
        Alert alert = new Alert(Alert.AlertType.ERROR, "Erro ao tentar salvar ministerio. Tente novamente.", ButtonType.OK);
        alert.show();
    }

    @Override
    protected void informarErroSistema() {
        GeradorAlert.alertErroDeSistema();

    }

    private void configEvents() {
        btnBuscarLider.addEventHandler(ActionEvent.ACTION, this::buscarLider);
        btnBuscarParticipante.addEventHandler(ActionEvent.ACTION, this::buscarParticipante);
        tableLider.setOnMouseClicked(this::selecionarLider);
        tableParticipantes.setOnMouseClicked(this::selecionarParticipante);
    }

    private void buscarLider(ActionEvent event) {
        String nomePesquisa = txtFilterLider.getText();

        if (nomePesquisa == null || nomePesquisa.isBlank()) {
            AlterTableView.setTable(tableLider, listMembrosPodemSerLider(), comparatorByNome);
            return;
        }

        List<MembroDto> listaResultados = findMembroDtoByNameInList(listMembrosPodemSerLider(), nomePesquisa);

        if (listaResultados.isEmpty()) {
            GeradorAlert.alertSemResultado();
            AlterTableView.setTable(tableLider, listMembrosPodemSerLider(), comparatorByNome);
            return;
        }

        AlterTableView.setTable(tableLider, listaResultados, comparatorByNome);
    }

    private void buscarParticipante(Event event) {
        String nomePesquisa = txtFilterParticipante.getText();

        if (nomePesquisa == null || nomePesquisa.isBlank()) {
            AlterTableView.setTable(tableParticipantes, listMembrosPodemSerParticipantes(), comparatorByNome);
            return;
        }

        List<MembroDto> listaResultados = findMembroDtoByNameInList(listMembrosPodemSerParticipantes(), nomePesquisa);

        if (listaResultados.isEmpty()) {
            GeradorAlert.alertSemResultado();
            AlterTableView.setTable(tableParticipantes, listMembrosPodemSerParticipantes(), comparatorByNome);
            return;
        }

        AlterTableView.setTable(tableParticipantes, listaResultados, comparatorByNome);
    }

    private void selecionarLider(Event event) {
        MembroDto membroSelected = tableLider.getSelectionModel().getSelectedItem();
        boolean selected = false;

        if (!membroSelected.isSelectedLider()) {
            selected = true;
        }

        getListMembroDto().get(getListMembroDto().indexOf(membroSelected)).setSelectedLider(selected);

        atualizarTabelas();
    }

    private void selecionarParticipante(Event event) {
        MembroDto membroSelected = tableParticipantes.getSelectionModel().getSelectedItem();
        boolean selected = false;

        if (!membroSelected.isSelectedParticipante()) {
            selected = true;
        }

        getListMembroDto().get(getListMembroDto().indexOf(membroSelected)).setSelectedParticipante(selected);

        atualizarTabelas();
    }

    protected void atualizarTabelas() {
        AlterTableView.setTable(tableLider, listMembrosPodemSerLider(), comparatorByNome);
        AlterTableView.setTable(tableParticipantes, listMembrosPodemSerParticipantes(), comparatorByNome);
    }

    /**
     * @return lista de membros que não foram selecionados como participantes
     */
    private List<MembroDto> listMembrosPodemSerLider() {
        return getListMembroDto().stream()
                .filter(m -> !m.isSelectedParticipante())
                .toList();
    }

    /**
     * @return lista de membros que não foram selecionados como líderes
     */
    private List<MembroDto> listMembrosPodemSerParticipantes() {
        return getListMembroDto().stream()
                .filter(m -> !m.isSelectedLider())
                .toList();
    }

    private List<MembroDto> findMembroDtoByNameInList(List<MembroDto> list, String nome) {
        return list.stream()
                .filter(m -> m.getNome().toLowerCase().contains(nome.toLowerCase()))
                .toList();
    }

    /**
     * Informa o id do ministerio em gerarDto().
     * Quando a ação de service não for para adicionar novo registro, deve ser informado o id por essa função.
     */
    protected void setIdToEditMinisterio(int id){
        if (id > 0){
            idMinisterioDto = id;
        }
    }

}
