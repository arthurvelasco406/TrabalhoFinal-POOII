package br.org.churcherp.churcherpbeta.controller.secretaria;

import java.net.URL;
import java.util.ResourceBundle;
import br.org.churcherp.churcherpbeta.controller.template.MembroFormTemplate;
import br.org.churcherp.churcherpbeta.dto.MembroDto;
import br.org.churcherp.churcherpbeta.service.MembroService;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import org.springframework.stereotype.Controller;

@Controller
public class CadastroMembroController extends MembroFormTemplate implements Initializable {

    private MembroService membroService;

//    @FXML
//    private AnchorPane formCadastroMembro;

    @FXML
    private Button btnCadastrar, btnCancelar;

    public CadastroMembroController (MembroService service){
        membroService = service;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        super.initializeComponents();
    }

    @Override
    protected boolean serviceSalvar(MembroDto o){
        if (o == null) return false;
        return membroService.addMembroDto(o);
    }

    @FXML
    public void cadastrarMembro() {
        super.salvar();
    }

    @FXML
    public void cancelarCadastro() {
        super.cancelarOperacao("Deseja sair da tela de cadastro? As informações não serão salvas.");
    }
}
