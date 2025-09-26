package fr.univartois.butinfo.ihm.model;

import javafx.beans.binding.IntegerBinding;
import javafx.collections.ObservableList;

public interface IBombermanController {
	public void initialize(GameMap gameMap);
	
	void bindCharacterToView(AbstractCharacter character);
	
	void printNbBomb(IntegerBinding nb);

	void displayBomb(AbstractBomb bomb);
	
	void displayHealth(IntegerBinding healthBinding);
	
	void storePlayerBombs(ObservableList<AbstractBomb> bombs);
	
	void updateEnemyCount(int count);

	void endGame(boolean won);
}
