package br.org.churcherp.churcherpbeta.controller.secretaria;

import java.net.URL;
import java.util.*;
import br.org.churcherp.churcherpbeta.Router;
import br.org.churcherp.churcherpbeta.controller.template.MinisterioFormTemplate;
import br.org.churcherp.churcherpbeta.dto.MembroDto;
import br.org.churcherp.churcherpbeta.dto.MinisterioDto;
import br.org.churcherp.churcherpbeta.enums.Url;
import br.org.churcherp.churcherpbeta.service.MembroService;
import br.org.churcherp.churcherpbeta.service.MinisterioService;
import br.org.churcherp.churcherpbeta.util.ConversorData;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import br.org.churcherp.churcherpbeta.util.GeradorAlert;
import org.springframework.stereotype.Controller;

@Controller
public class EditarMinisterioController extends MinisterioFormTemplate implements Initializable {
    private MinisterioService ministerioService;
    private MembroService membroService;
    private static int idMinisterioEditado;
    private ArrayList<MembroDto> listMembroDto;

    @FXML
    private Button btnCadastrar, btnCancelar;

    public EditarMinisterioController(MinisterioService serviceMinisterio, MembroService serviceMembro) {
        this.ministerioService = serviceMinisterio;
        this.membroService = serviceMembro;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            validationIdMinisterio(idMinisterioEditado);
            listMembroDto = membroService.findAll();
            super.initializeComponents();
            importarDados();
        } catch (Exception e) {
            System.out.println(e);
            GeradorAlert.alertErroDeSistema("editar ministério", "Você será redirecionado para a página de ministérios");
            Router.navegar(Url.MINISTERIOS);
        }
    }

    @Override
    protected boolean serviceSalvar(MinisterioDto o) {
        return ministerioService.update(o);
    }

    @Override
    protected ArrayList<MembroDto> getListMembroDto() {
        return this.listMembroDto;
    }

    public static boolean setIdMinisterioEditado(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Erro: Parâmetro Id [" + id + "] inválido para editar ministério.");
        }
        idMinisterioEditado = id;
        return true;
    }

    private void validationIdMinisterio(int id) throws IllegalArgumentException {
        Optional<MinisterioDto> opMinisterio = ministerioService.findById(id);
        if (opMinisterio.isEmpty()) {
            throw new IllegalArgumentException("Erro: Parâmetro Id [" + id + "] inválido. Não existe ministério com esse id.");
        }
    }

    private void importarDados() {
        MinisterioDto ministerioDto = ministerioService.findById(idMinisterioEditado).get();
        super.txtNome.setText(ministerioDto.getNome());
        super.txtDataCriacao.setText(ConversorData.converterLocalDate(ministerioDto.getDtCriacao()));

        listMembroDto.stream().forEach(m -> {
            if (ministerioDto.getLideres().contains(m)) m.setSelectedLider(true);
            else if (ministerioDto.getParticipantes().contains(m)) m.setSelectedParticipante(true);
        });

        super.atualizarTabelas();
    }

    @FXML
    public void editarMinisterio() {
        super.setIdToEditMinisterio(idMinisterioEditado);
        super.salvar();
    }

    @FXML
    public void cancelarEdicao() {
        super.cancelarOperacao("Deseja sair da tela de edição? As informações não serão salvas.");
    }

    public void excluirMinisterio() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText("Deseja realmente excluir esse ministério? Após excluir não poderá recuperar.");
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                boolean removido = ministerioService.removeById(idMinisterioEditado);
                if (!removido) {
                    GeradorAlert.alertErroAoRemover();
                    return;
                }

                GeradorAlert.alertRemovidoComSucesso();
                Router.navegar(Url.MINISTERIOS);

            } catch (Exception e) {
                e.printStackTrace();
                GeradorAlert.alertErroDeSistema();
            }
        }
    }

}
