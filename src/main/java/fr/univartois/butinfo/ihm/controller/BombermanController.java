package fr.univartois.butinfo.ihm.controller;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.NoSuchElementException;

import fr.univartois.butinfo.ihm.model.AbstractBomb;
import fr.univartois.butinfo.ihm.model.AbstractCharacter;
import fr.univartois.butinfo.ihm.model.Bomberman;
import fr.univartois.butinfo.ihm.model.GameMap;
import fr.univartois.butinfo.ihm.model.IBombermanController;
import fr.univartois.butinfo.ihm.model.Player;
import fr.univartois.butinfo.ihm.model.Tile;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.IntegerBinding;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.HPos;
import javafx.geometry.VPos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BombermanController implements IBombermanController{

    @FXML private GridPane backgroundGrid;
    @FXML private GridPane gameGrid;
    @FXML private Label labelEnemies;
    @FXML private Label labelBombs;
    @FXML private Label labelGameStatus;
    @FXML private Label labelPv;
    @FXML private Button buttonRestart;
    @FXML private Button buttonInventory;
    
    private Bomberman facade;
    private Scene scene;
    private ImageView [][] gridImage;
    private GameMap gameMap;
    private List<AbstractBomb> playerBombs;
    private Stage primaryStage;
    private Scene mainScene; 
    private Player player;

    @FXML
    void OnReset(ActionEvent event) {
        gameGrid.getChildren().clear();

        labelGameStatus.setVisible(false);
        labelGameStatus.setText("");
        labelGameStatus.setStyle("");

        facade.initMap();
        player = facade.getPlayer();
        
        updateEnemyCount(facade.getEnemies().size());

        buttonInventory.setDisable(false);  

        enableInput();
        
        scene.getRoot().requestFocus();
    }

    private void enableInput() {
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case UP -> facade.moveUp(facade.getPlayer());
                case DOWN -> facade.moveDown(facade.getPlayer());
                case LEFT -> facade.moveLeft(facade.getPlayer());
                case RIGHT -> facade.moveRight(facade.getPlayer());
                case SPACE -> facade.dropBomb();
            }
        });
    }

    public void initialize(GameMap gameMap) {
        this.gameMap = gameMap;
        gridImage = new ImageView[gameMap.getHeight()][gameMap.getWidth()];

        gameGrid.getChildren().clear();

        for (int i = 0; i < gameMap.getHeight(); i++) {
            for (int j = 0; j < gameMap.getWidth(); j++) {
                gridImage[i][j] = new ImageView();
                Tile tile = gameMap.get(i, j);

                // Listener pour les explosions
                tile.explodedProperty().addListener((obs, wasExploded, isNowExploded) -> {
                    if (isNowExploded) {
                        showExplosion(tile);
                    }
                });

                gridImage[i][j].setFitHeight(32);
                gridImage[i][j].setFitWidth(32);
                gridImage[i][j].setImage(loadImage("lawn"));

                gridImage[i][j].imageProperty().bind(
                    Bindings.createObjectBinding(() -> loadImage(tile.getContent().getName()), tile.getContentProperty())
                );

                gameGrid.add(gridImage[i][j], j, i);
            }
        }

        if (facade.getPlayer() != null) {
            facade.getPlayer().healthProperty().addListener((obs, oldVal, newVal) -> {
                if (newVal.intValue() <= 0) {
                    endGame(false);
                }
            });
        }
    }


    private Image loadImage(String name) {        
        try {
            URL url = getClass().getResource("/fr/univartois/butinfo/ihm/image/" + name + ".png");
            return new Image(url.toExternalForm(), 32, 32, true, true);

        } catch (NullPointerException | IllegalArgumentException e) {
            throw new NoSuchElementException("Image non trouvée : " + "/fr/univartois/butinfo/ihm/image/" + name + ".png", e);
        }

    }

    
    public void setFacade(Bomberman facade) {
		this.facade = facade;
	}
    

    public void bindCharacterToView(AbstractCharacter character) {
        ImageView characterImage = new ImageView(loadImage(character.getName()));
        characterImage.setFitWidth(24);
        characterImage.setFitHeight(24);

        GridPane.setConstraints(characterImage, character.getColumn(), character.getRow());
        gameGrid.getChildren().add(characterImage);
        characterImage.toFront();
        
        
        character.getRowProperty().addListener((observable, oldValue, newValue) -> 
        GridPane.setConstraints(characterImage, character.getColumn(), newValue.intValue()));

        character.getColumnProperty().addListener((observable, oldValue, newValue) -> 
        GridPane.setConstraints(characterImage, newValue.intValue(), character.getRow()));
        GridPane.setHalignment(characterImage, HPos.CENTER);
        GridPane.setValignment(characterImage, VPos.CENTER);
        
        character.healthProperty().addListener((obs, oldHealth, newHealth) -> {
            if (newHealth.intValue() <= 0) {
                gameGrid.getChildren().remove(characterImage);
            }
        });

    }
    
    public void setScene(Scene scene) {
        this.scene = scene;

        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case UP -> facade.moveUp(facade.getPlayer());
                case DOWN -> facade.moveDown(facade.getPlayer());
                case LEFT -> facade.moveLeft(facade.getPlayer());
                case RIGHT -> facade.moveRight(facade.getPlayer());
                case SPACE -> facade.dropBomb();
            }
        });
    }

	public void printNbBomb(IntegerBinding nb) {
		labelBombs.textProperty().unbind();
		labelBombs.textProperty().bind(Bindings.concat("Il vous reste ", nb, " bombes."));
	}

	
	@Override
	public void displayBomb(AbstractBomb bomb) {
	    ImageView bombImage = new ImageView(loadImage(bomb.getName()));
	    bombImage.setFitWidth(20);
	    bombImage.setFitHeight(20);

	    GridPane.setConstraints(bombImage, bomb.getColumn(), bomb.getRow());
	    gameGrid.getChildren().add(bombImage);
	    bombImage.toFront();
	    GridPane.setHalignment(bombImage, HPos.CENTER);
        GridPane.setValignment(bombImage, VPos.CENTER);
        
        bomb.explodedProperty().addListener((obs, wasExploded, isNowExploded) -> {
            if (isNowExploded) {
                gameGrid.getChildren().remove(bombImage);
            }
        });
	}

	private void showExplosion(Tile tile) {
	    Image explosionImage = loadImage("explosion");
	    ImageView explosionView = new ImageView(explosionImage);
	    explosionView.setFitWidth(32);
	    explosionView.setFitHeight(32);

	    GridPane.setConstraints(explosionView, tile.getColumn(), tile.getRow());
	    gameGrid.getChildren().add(explosionView);

	    Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(3), e -> {
	        gameGrid.getChildren().remove(explosionView);
	    }));
	    timeline.setCycleCount(1);
	    timeline.play();
	}
	
	public void displayHealth(IntegerBinding healthBinding) {
		labelPv.textProperty().unbind();
		labelPv.textProperty().bind(healthBinding.asString("Vie : %d"));
	}
	

	
	public void setPrimaryStage(Stage stage) {
	    this.primaryStage = stage;
	}

	public void setMainScene(Scene scene) {
	    this.mainScene = scene;
	}
	
	public Player getPlayer() {
	    return player;
	}
	
	@FXML
	public void openInventory() {	    
	    try {
	        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univartois/butinfo/ihm/view/BombSelectionView.fxml"));
	        Parent root = loader.load();

	        BombSelectionController selectionController = loader.getController();
	        selectionController.setPrimaryStage(primaryStage);
	        selectionController.setMainScene(mainScene);
	        selectionController.setFacade(facade);

	        selectionController.setBombList(
	            FXCollections.observableArrayList(facade.getPlayer().getPlayerBomb())
	        );

	        Scene inventoryScene = new Scene(root);
	        primaryStage.setScene(inventoryScene);
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
	
	public void updateEnemyCount(int count) {
	    labelEnemies.setText("Ennemis : " + count);
	}
	
	public void storePlayerBombs(ObservableList<AbstractBomb> bombs) {
	    this.playerBombs = bombs;
	}
	
	public ObservableList<AbstractBomb> getPlayerBomb() {
	    return player.getPlayerBomb();
	}
	
	public void endGame(boolean won) {
        if (won) {
            labelGameStatus.setText("Bravo, vous avez gagné !");
            labelGameStatus.setStyle("-fx-background-color: white; -fx-text-fill: green; -fx-font-weight: bold; -fx-padding: 5px;");
        } else {
            labelGameStatus.setText("Game Over, vous avez perdu !");
            labelGameStatus.setStyle("-fx-background-color: white; -fx-text-fill: red; -fx-font-weight: bold; -fx-padding: 5px;");
        }

        labelGameStatus.setVisible(true);
        labelEnemies.setText("");
        
        scene.setOnKeyPressed(null);

        buttonInventory.setDisable(true);
        buttonRestart.setDisable(false);
    }


}