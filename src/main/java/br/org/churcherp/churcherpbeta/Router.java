package br.org.churcherp.churcherpbeta;

import br.org.churcherp.churcherpbeta.enums.Url;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.io.IOException;

public class Router {

    /**
     * Faz a navegação para uma página do sistema.
     * @param url opção da classe Enum Urls
     */
    public static void navegar(Url url) {
        if (url != null) {
            try {
                App.setRoot(url.getDescricao());
            } catch (IOException ioe) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Erro interno ao tentar navegar para "+url.getDescricao()+". Tente novamente.", ButtonType.OK);
                alert.show();
                throw new RuntimeException(ioe);
            } catch (Exception e){
                throw new RuntimeException(e);
            }
        }
    }
}
