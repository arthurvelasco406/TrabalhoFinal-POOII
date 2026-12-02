package br.org.churcherp.churcherpbeta;

import br.org.churcherp.churcherpbeta.dao.*;
import br.org.churcherp.churcherpbeta.enums.*;
import br.org.churcherp.churcherpbeta.model.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import java.io.IOException;

public class App extends Application {
    private static Scene scene;
    private Image icon = new Image(getClass().getResourceAsStream("/assets/images/icon.jpg"));
    private static ConfigurableApplicationContext springContext;

    public static void main(String[] args){
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFxml(Url.MEMBROS.getDescricao()));
        stage.setScene(scene);
        stage.getIcons().add(icon);
        stage.show();
    }

    @Override
    public void init(){
        springContext = SpringApplication.run(SpringCoreApplication.class);
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFxml(fxml));
    }

    private static Parent loadFxml(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("fxml/"+fxml+".fxml"));
        fxmlLoader.setControllerFactory(springContext::getBean);
        return fxmlLoader.load();
    }
}
