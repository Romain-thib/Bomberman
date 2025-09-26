package fr.univartois.butinfo.ihm;

import java.io.IOException;

import fr.univartois.butinfo.ihm.controller.BombermanController;
import fr.univartois.butinfo.ihm.model.Bomberman;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * La classe BombermanApplication illustre le fonctionnement d'une {@link Application} JavaFX.
 *
 * (c) 2022-2025 Romain Wallon - Université d'Artois.
 */
public class BombermanApplication extends Application {

	@Override
	public void start(Stage stage) throws IOException {
	    // Chargement de l'interface
	    FXMLLoader fxmlLoader = new FXMLLoader(
	        getClass().getResource(
	            "/fr/univartois/butinfo/ihm/view/Bomberman.fxml"
	        )
	    );
	    Parent viewContent = fxmlLoader.load();

	    BombermanController controller = fxmlLoader.getController();
	    controller.setPrimaryStage(stage);

	    Scene mainScene = new Scene(viewContent, 1300, 800);
	    controller.setMainScene(mainScene);
	    controller.setScene(mainScene);

	    Bomberman bomberman = new Bomberman();
	    controller.setFacade(bomberman);
	    bomberman.setController(controller);
	    
	    bomberman.initMap();

	    stage.setScene(mainScene);
	    stage.setTitle("Bomberman");
	    stage.show();

	    mainScene.getRoot().requestFocus();

	    System.out.println("Le jeu Bomberman a bien démarré !");
	}

    public static void main(String[] args) {
        launch();
    }
}
