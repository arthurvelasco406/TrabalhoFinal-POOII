package br.org.churcherp.churcherpbeta.controller.secretaria;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import br.org.churcherp.churcherpbeta.Router;
import br.org.churcherp.churcherpbeta.enums.Url;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import org.springframework.stereotype.Controller;

@Controller
public class SecretariaMenuController implements Initializable {

    @FXML
    private Button btnSecretariaMenuMembro;

    @FXML
    private Button btnSecretariaMenuMinisterio;

    @FXML
    private Button btnSecretariaMenuRelatorio;

    @FXML
    private HBox hBoxSecretariaMenu;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    @FXML
    public void navegarMembros() throws IOException {
        Router.navegar(Url.MEMBROS);
    }
    
    @FXML
    public void navegarMinisterios() throws IOException {
        Router.navegar(Url.MINISTERIOS);
    }

}
