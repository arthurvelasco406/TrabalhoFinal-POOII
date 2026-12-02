package br.org.churcherp.churcherpbeta.controller;

import java.net.URL;
import java.util.ResourceBundle;

import br.org.churcherp.churcherpbeta.Router;
import br.org.churcherp.churcherpbeta.enums.Url;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import org.springframework.stereotype.Controller;

@Controller
public class MenuLateralController implements Initializable {

    @FXML
    private ImageView imgLogo;

    @FXML
    private VBox vboxMenu;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

    }

    @FXML
    public void navegarSecretaria() {
        Router.navegar(Url.MEMBROS);
    }

    @FXML
    public void navegarEnsino() {
        Router.navegar(Url.LISTAS_CHAMADA);
    }
}
