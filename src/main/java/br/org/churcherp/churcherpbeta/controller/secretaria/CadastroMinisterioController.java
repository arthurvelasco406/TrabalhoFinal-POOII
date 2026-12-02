package br.org.churcherp.churcherpbeta.controller.secretaria;

import java.net.URL;
import java.util.*;
import br.org.churcherp.churcherpbeta.controller.template.MinisterioFormTemplate;
import br.org.churcherp.churcherpbeta.dto.MembroDto;
import br.org.churcherp.churcherpbeta.dto.MinisterioDto;
import br.org.churcherp.churcherpbeta.service.MembroService;
import br.org.churcherp.churcherpbeta.service.MinisterioService;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import org.springframework.stereotype.Controller;

@Controller
public class CadastroMinisterioController extends MinisterioFormTemplate implements Initializable {

    private MinisterioService ministerioService;
    private MembroService membroService;
    private ArrayList<MembroDto> listMembroDto;

    @FXML
    private Button btnCadastrar, btnCancelar;

    public CadastroMinisterioController(MinisterioService serviceMinisterio, MembroService serviceMembro){
        this.ministerioService = serviceMinisterio;
        this.membroService = serviceMembro;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listMembroDto = membroService.findAll();
//        resetarAtributoSelected();   ACHO QUE NÃO PRECISA FAZER ISSO
        super.initializeComponents();
    }

    @Override
    protected ArrayList<MembroDto> getListMembroDto() {
        return this.listMembroDto;
    }

    @Override
    protected boolean serviceSalvar(MinisterioDto o) {
        if (o == null) return false;
        return ministerioService.addMinisterioDto(o);
    }

    @FXML
    public void cadastrarMinisterio() {
        super.salvar();
    }

    @FXML
    public void cancelarCadastro() {
        super.cancelarOperacao("Deseja sair da tela de cadastro? As informações não serão salvas.");
    }

}
