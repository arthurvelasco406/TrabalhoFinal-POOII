package br.org.churcherp.churcherpbeta.controller.secretaria;

import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;
import br.org.churcherp.churcherpbeta.Router;
import br.org.churcherp.churcherpbeta.controller.util.AlterTableView;
import br.org.churcherp.churcherpbeta.dto.MembroDto;
import br.org.churcherp.churcherpbeta.dto.MinisterioDto;
import br.org.churcherp.churcherpbeta.enums.Url;
import br.org.churcherp.churcherpbeta.service.MinisterioService;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import br.org.churcherp.churcherpbeta.util.GeradorAlert;
import org.springframework.stereotype.Controller;

@Controller
public class MinisterioController implements Initializable {

    private MinisterioService ministerioService;
    private ArrayList<MinisterioDto> listMinisterioDto;

    @FXML
    private Button btnBuscar, btnNovo, btnEditarMinisterio;

    @FXML
    private TableView<MinisterioDto> tableMinisterios;

    @FXML
    private TableColumn<MinisterioDto, String> colMinisterio;

    @FXML
    private TableView<MembroDto> tableLideres;

    @FXML
    private TableColumn<MembroDto, String> colLiderNome;

    @FXML
    private TableColumn<MembroDto, LocalDate> colLiderIdade;

    @FXML
    private TableView<MembroDto> tableMembros;

    @FXML
    private TableColumn<MembroDto, String> colMembrosNome;

    @FXML
    private TableColumn<MembroDto, LocalDate> colMembrosIdade;

    @FXML
    private TextField txtFilterNome;

    public MinisterioController(MinisterioService serviceMinisterio){
        this.ministerioService = serviceMinisterio;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listMinisterioDto = ministerioService.findAll();

        colMinisterio.setCellValueFactory(new PropertyValueFactory<>("nome"));

        colLiderNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colLiderIdade.setCellValueFactory(new PropertyValueFactory<>("idade"));

        colMembrosNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colMembrosIdade.setCellValueFactory(new PropertyValueFactory<>("idade"));

        listarTodosMinisterio();
    }

    private void listarTodosMinisterio() {
        AlterTableView.setTable(tableMinisterios, listMinisterioDto);
    }

    @FXML
    public void buscarMinisterio() {
        String nomePesquisa = txtFilterNome.getText();

        if (nomePesquisa == null || nomePesquisa.equals("")) {
            listarTodosMinisterio();
            return;
        }

        ArrayList lista = new ArrayList();

        lista.addAll(ministerioService.findByName(nomePesquisa));

        if (lista.isEmpty()) {
            GeradorAlert.alertSemResultado();
            listarTodosMinisterio();
            return;
        }

        AlterTableView.setTable(tableMinisterios, lista);
    }

    @FXML
    public void openCadastroMinisterio() {
        Router.navegar(Url.CADASTRO_MINISTERIO);
    }

    @FXML
    public void openEditarMinisterio() {
        MinisterioDto selecionado = tableMinisterios.getSelectionModel().getSelectedItem();
        boolean confereId = EditarMinisterioController.setIdMinisterioEditado(selecionado.getId());
        if (confereId) {
            Router.navegar(Url.EDITAR_MINISTERIO);
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Erro ao enviar os dados do ministério para a tela de edição. Tente novamente.", ButtonType.OK);
            alert.show();
        }
    }

    @FXML
    public void tableRowClick() {
        MinisterioDto selecionado = tableMinisterios.getSelectionModel().getSelectedItem();

        if (selecionado != null) {
            ArrayList<MembroDto> lideres = new ArrayList<>(selecionado.getLideres());
            ArrayList<MembroDto> participantes = new ArrayList<>(selecionado.getParticipantes());

            AlterTableView.setTable(tableLideres, lideres);
            AlterTableView.setTable(tableMembros, participantes);

            btnEditarMinisterio.setDisable(false);
        }
    }
}
