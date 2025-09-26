	package fr.univartois.butinfo.ihm.controller;
	
	import fr.univartois.butinfo.ihm.model.AbstractBomb;
	import fr.univartois.butinfo.ihm.model.Bomberman;
	import javafx.collections.FXCollections;
	import javafx.collections.ObservableList;
	import javafx.fxml.FXML;
	import javafx.scene.Scene;
	import javafx.scene.control.Button;
	import javafx.scene.control.Label;
	import javafx.scene.control.ListView;
	import javafx.scene.image.Image;
	import javafx.scene.image.ImageView;
	import javafx.stage.Stage;
	
	public class BombSelectionController {
	
		@FXML private ListView<AbstractBomb> bombListView;
	    @FXML private Label bombNameLabel;
	    @FXML private Label bombDescriptionLabel;
	    @FXML private ImageView bombImageView;
	    @FXML private Button validateButton;
	    @FXML private Button cancelButton;
	
	    private ObservableList<AbstractBomb> bombList = FXCollections.observableArrayList();
	    private AbstractBomb selectedBomb;

	    private Scene mainScene;
	    private Bomberman bombermanFacade;
	    private Stage primaryStage;
	
	    @FXML
	    public void initialize() {
	        bombListView.setItems(bombList);

	        bombListView.getSelectionModel().selectedItemProperty().addListener((obs, oldBomb, newBomb) -> {
	            if (newBomb != null) {
	                selectedBomb = newBomb;
	                bombNameLabel.setText(newBomb.getName());
	                bombDescriptionLabel.setText(newBomb.getDescription());
	                
	                try {
	                    String imagePath = "/fr/univartois/butinfo/ihm/image/" + newBomb.getName() + ".png";
	                    bombImageView.setImage(new Image(getClass().getResource(imagePath).toExternalForm()));
	                } catch (Exception e) {
	                    System.out.println("Image non trouvée pour : " + newBomb.getName());
	                }
	            }
	        });

	        validateButton.setOnAction(e -> validateSelection());
	        cancelButton.setOnAction(e -> cancelSelection());
	    }
	
	    public void setBombList(ObservableList<AbstractBomb> bombs) {
	        bombListView.setItems(bombs);
	    }
	
	    @FXML
	    public void validateSelection() {
	        int selectedIndex = bombListView.getSelectionModel().getSelectedIndex();
	        if (selectedIndex >= 0) {
	            bombermanFacade.dropBomb(selectedIndex);
	        }
	        Stage stage = (Stage) bombListView.getScene().getWindow();
	        stage.setScene(mainScene);
	    }
	
	    @FXML
	    public void cancelSelection() {
	        primaryStage.setScene(mainScene);
	    }
	    

	    
	    public void setMainScene(Scene scene) {
	        this.mainScene = scene;
	    }
	
	    public void setFacade(Bomberman facade) {
	        this.bombermanFacade = facade;
	    }
	    
	    public void setPrimaryStage(Stage stage) {
	        this.primaryStage = stage;
	    }
	}
