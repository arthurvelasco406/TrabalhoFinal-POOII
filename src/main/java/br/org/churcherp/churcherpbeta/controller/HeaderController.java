package br.org.churcherp.churcherpbeta.controller;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.HBox;
import org.springframework.stereotype.Controller;

@Controller
public class HeaderController implements Initializable {

    @FXML
    HBox hBoxHeader, hBoxInterno;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }
    
}
