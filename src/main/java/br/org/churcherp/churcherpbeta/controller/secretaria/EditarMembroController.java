package br.org.churcherp.churcherpbeta.controller.secretaria;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import br.org.churcherp.churcherpbeta.Router;
import br.org.churcherp.churcherpbeta.controller.template.MembroFormTemplate;
import br.org.churcherp.churcherpbeta.dto.MembroDto;
import br.org.churcherp.churcherpbeta.enums.*;
import br.org.churcherp.churcherpbeta.service.MembroService;
import br.org.churcherp.churcherpbeta.util.ConversorData;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import br.org.churcherp.churcherpbeta.util.GeradorAlert;
import javafx.scene.layout.AnchorPane;
import org.springframework.stereotype.Controller;

@Controller
public class EditarMembroController extends MembroFormTemplate implements Initializable {

    private static int idMembroEditado;
    private MembroService membroService;

    @FXML
    private AnchorPane formEditarMembro;

    @FXML
    private Button btnCadastrar, btnCancelar;

    public EditarMembroController(MembroService serviceMembro){
        this.membroService = serviceMembro;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        super.initializeComponents();
        try {
            idValidation(idMembroEditado);
            importarDadosMembro();
        } catch (Exception e) {
            e.printStackTrace();
            Router.navegar(Url.MEMBROS);
            GeradorAlert.alertErroDeSistema("editar membro", "Você será redirecionado para a página de membros");
        }
    }

    public static boolean setIdMembroToEdit(int id) throws IllegalArgumentException {
        if (id <= 0) {
            throw new IllegalArgumentException("Erro: Parâmetro Id [" + id + "] inválido para editar membro.");
        }
        idMembroEditado = id;
        return true;
    }

    private void idValidation(int id) throws IllegalArgumentException {
        Optional<MembroDto> opMembro = membroService.findById(id);
        if (opMembro.isEmpty()) {
            throw new IllegalArgumentException("Erro: Parâmetro Id [" + id + "] inválido. Não existe membro com esse id.");
        }
    }

    private void importarDadosMembro() {
        MembroDto membroDto = membroService.findById(idMembroEditado).get();
        //Campos obrigatórios
        txtNome.setText(membroDto.getNome());
        txtDataNascimento.setText(ConversorData.converterLocalDate(membroDto.getDtNascimento()));
        if (membroDto.getSexo() == Sexo.FEMININO) radioSexoF.setSelected(true);
        cboxEstadoCivil.getSelectionModel().select(membroDto.getEstadoCivil().getDescricao());
        cboxSituacao.getSelectionModel().select(membroDto.getStatus().getDescricao());
        //Não obrigatórios
        if (membroDto.getEndereco() != null) txtEndereco.setText(membroDto.getEndereco());
        if (membroDto.getTelefone() != null) txtTelefone.setText(membroDto.getTelefone());
        if (membroDto.getEmail() != null) txtEmail.setText(membroDto.getEmail());
        if (membroDto.getDtEntrada() != null)
            txtDataEntrada.setText(ConversorData.converterLocalDate(membroDto.getDtEntrada()));
        if (membroDto.getDtBatismo() != null)
            txtDataBatismo.setText(ConversorData.converterLocalDate(membroDto.getDtBatismo()));
        if (membroDto.getCpf() != null) txtCpf.setText(membroDto.getCpf());
        if (membroDto.isDizimista()) radioDizimoSim.setSelected(true);
        if (membroDto.getCargo() != null) cboxCargo.getSelectionModel().select(membroDto.getCargo().getDescricao());
        if (membroDto.getObs() != null) txtObservacoes.setText(membroDto.getObs());
    }

    @FXML
    public void editarMembro() {
        super.setIdToEditMembro(idMembroEditado);
        super.salvar();
    }

    @Override
    public boolean serviceSalvar(MembroDto o){
        return membroService.updateMembroDto(o);
    }

    @FXML
    public void cancelarEdicao() {
        super.cancelarOperacao("Deseja sair da tela de edição? As alterações não serão salvas.");
    }

    @FXML
    public void excluirMembro() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText("Deseja realmente excluir esse membro? Após excluir não poderá recuperar.");
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                boolean removido = membroService.removeById(idMembroEditado);
                if (!removido) {
                    GeradorAlert.alertErroAoRemover();
                    return;
                }

                GeradorAlert.alertRemovidoComSucesso();
                Router.navegar(Url.MEMBROS);

            } catch (Exception e) {
                e.printStackTrace();
                GeradorAlert.alertErroDeSistema();
            }
        }
    }
}
