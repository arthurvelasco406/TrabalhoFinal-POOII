package br.org.churcherp.churcherpbeta.controller.secretaria;

import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ResourceBundle;
import br.org.churcherp.churcherpbeta.Router;
import br.org.churcherp.churcherpbeta.dto.MembroDto;
import br.org.churcherp.churcherpbeta.enums.Url;
import br.org.churcherp.churcherpbeta.service.MembroService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.image.ImageView;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import br.org.churcherp.churcherpbeta.enums.Sexo;
import br.org.churcherp.churcherpbeta.util.GeradorAlert;
import org.springframework.stereotype.Controller;

@Controller
public class MembroController implements Initializable {

    private MembroService membroService;
    private ArrayList<MembroDto> listMembroDto;

    @FXML
    private Button btnMenuSecretaria, btnBuscar, btnNovo, btnEditarMembro;

    @FXML
    private TextField txtFilterNome;

    @FXML
    private TableView<MembroDto> tableMembros;

    @FXML
    private TableColumn<MembroDto, String> colNome;

    @FXML
    private TableColumn<MembroDto, String> colTelefone;

    @FXML
    private TableColumn<MembroDto, LocalDate> colIdade;

    //Previa
    @FXML
    private Label labelCargoPrevia, labelNomePrevia, labelSituacaoPrevia;

    @FXML
    private ImageView imgFotoPerfil;

    //Filtro
    @FXML
    private Label labelTotalQtd, labelBtnAdolescentesQtd, labelBtnAdultosQtd, labelBtnCriancasQtd,
            labelBtnHomensQtd, labelBtnIdososQtd, labelBtnMulheresQtd;

    @FXML
    private Button btnFilterAdultos, btnFilterCriancas, btnFilterHomens, btnFilterIdosos, btnFilterJovens,
            btnFilterMulheres;

    public MembroController(MembroService serviceMembro){
        this.membroService = serviceMembro;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listMembroDto = membroService.findAll();

        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        colIdade.setCellValueFactory(new PropertyValueFactory<>("idade"));

        listarTodosMembros();
        initializeFiltroMembros();
    }

    private void initializeFiltroMembros() {
        int total = 0;
        int homens = 0;
        int mulheres = 0;
        int criancas = 0;
        int adolescentes = 0;
        int adultos = 0;
        int idosos = 0;

        for (MembroDto m : listMembroDto) {
            if (m.getSexo() == Sexo.MASCULINO) homens++;
            else mulheres++;

            int idade = m.getIdade();
            if (idade <= 11){
                criancas++;
                total++;
                continue;
            }

            if (idade >= 12 && idade <= 17){
                adolescentes++;
                total++;
                continue;
            }

            if (idade >= 18) {
                adultos++;
                total++;
                if (idade >= 60) idosos++;
            }
        }

        labelTotalQtd.setText(String.valueOf(total));
        labelBtnHomensQtd.setText(String.valueOf(homens));
        labelBtnMulheresQtd.setText(String.valueOf(mulheres));
        labelBtnCriancasQtd.setText(String.valueOf(criancas));
        labelBtnAdolescentesQtd.setText(String.valueOf(adolescentes));
        labelBtnAdultosQtd.setText(String.valueOf(adultos));
        labelBtnIdososQtd.setText(String.valueOf(idosos));
    }

    public void setTableMembros(List<MembroDto> list) {
        if (list == null) {
            throw new IllegalArgumentException("Erro (MembroController): Parametro lista de setTableMembros() é nulo");
        }

        ObservableList<MembroDto> listaMembros = FXCollections.observableArrayList();
        listaMembros.addAll(list);
        Collections.sort(listaMembros);
        tableMembros.setItems(listaMembros);
    }

    @FXML
    public void listarTodosMembros() {
        setTableMembros(listMembroDto);
    }

    @FXML
    public void buscarMembro() {
        String nomePesquisa = txtFilterNome.getText();
        if (nomePesquisa == null || nomePesquisa.isEmpty()) {
            listarTodosMembros();
            return;
        }

        ArrayList<MembroDto> listaResposta = new ArrayList();

        listaResposta.addAll(membroService.findByNome(nomePesquisa));

        if (listaResposta.isEmpty()) {
            GeradorAlert.alertSemResultado();
            listarTodosMembros();
            return;
        }

        setTableMembros(listaResposta);
    }

    @FXML
    public void openCadastroMembro() {
        Router.navegar(Url.CADASTRO_MEMBRO);
    }

    @FXML
    public void tableRowClick() {
        MembroDto selectedMembro = tableMembros.getSelectionModel().getSelectedItem();

        if (selectedMembro == null) return;

        labelNomePrevia.setText(selectedMembro.getNome());
        labelSituacaoPrevia.setText(selectedMembro.getStatus().getDescricao());

        if (selectedMembro.getCargo() != null) {
            labelCargoPrevia.setText(selectedMembro.getCargo().getDescricao());
        }

        btnEditarMembro.setDisable(false);
    }

    @FXML
    public void openEditarMembro() {
        MembroDto selectedMembro = tableMembros.getSelectionModel().getSelectedItem();
        boolean confereId = EditarMembroController.setIdMembroToEdit(selectedMembro.getId());

        if (!confereId) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Erro ao enviar os dados do membro para a tela de edição. Tente novamente.", ButtonType.OK);
            alert.show();
        }

        Router.navegar(Url.EDITAR_MEMBRO);
    }

    //FILTROS
    private void filtrarPorSexo(Sexo sexo) {
        List<MembroDto> listaFiltrada = listMembroDto.stream()
                .filter(m -> m.getSexo() == sexo)
                .toList();
        setTableMembros(listaFiltrada);
    }

    private void filtrarPorIdade(int inicio, int fim) {
        if (inicio > fim) {
            throw new IllegalArgumentException("Erro (MembroController): Parametros de filtrarPorIdade() são inválidos. Inicio maior que fim.");
        }

        List<MembroDto> listaFiltrada = listMembroDto.stream()
                .filter(m -> m.getIdade() >= inicio && m.getIdade() <= fim)
                .toList();
        setTableMembros(listaFiltrada);
    }

    @FXML
    public void filtrarHomens() {
        filtrarPorSexo(Sexo.MASCULINO);
    }

    @FXML
    public void filtrarMulheres() {
        filtrarPorSexo(Sexo.FEMININO);
    }

    @FXML
    public void filtrarCriancas() {
        filtrarPorIdade(0, 11);
    }

    @FXML
    public void filtrarAdolescentes() {
        filtrarPorIdade(12, 17);
    }

    @FXML
    public void filtrarAdultos() {
        filtrarPorIdade(18, 999);
    }

    @FXML
    public void filtrarIdosos() {
        filtrarPorIdade(60, 999);
    }
}
