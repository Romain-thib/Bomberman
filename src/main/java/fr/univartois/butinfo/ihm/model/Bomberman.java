package fr.univartois.butinfo.ihm.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Bomberman{
	
	Random r = new Random();
	
	GameMap gameMap;

	private IBombermanController controller;
	
	private Player player;
	
	private List<Enemy> enemies = new ArrayList<>();
	private static final int NUM_ENEMIES = 5;
		
	private static final int WIDTH = 15;
    private static final int HEIGHT = 15;
	
	public void setController(IBombermanController controller) {
		this.controller = controller;
	}
	
	public Player getPlayer() {
	    return player;
	}
	
	public void initMap() {
	    gameMap = GameMapFactory.createMapWithRandomBrickWalls(HEIGHT, WIDTH, 15);
	    
	    if (controller != null) {
	        controller.initialize(gameMap);
	    }
	    
	    player = new Player(this);
	    if (controller != null) {
	        controller.storePlayerBombs(player.getPlayerBomb());
	        controller.displayHealth(player.healthProperty().add(0));
	        controller.printNbBomb(player.sizeBomb());
	    }
	    player.addBomb();
	    UpdateCharacter(player);
	    
	    if (controller != null) {
	        controller.bindCharacterToView(player);
	    }

	    player.healthProperty().addListener((obs, oldVal, newVal) -> {
	        if (newVal.intValue() <= 0) {
	            if (controller != null) {
	                controller.endGame(false);
	            }
	        }
	    });

	    UpdateEnnemies();
	    if (controller != null) {
	        controller.updateEnemyCount(enemies.size());
	    }
	}


	
	public void UpdateCharacter(AbstractCharacter player) {
		List<Tile> list = gameMap.getEmptyTiles();
		int randomNumber = r.nextInt(list.size());
		Tile randomTile = list.get(randomNumber);
		player.setPosition(randomTile.getRow(), randomTile.getColumn());
	}
	
	public void UpdateEnnemies() {
	    enemies.clear();
	    List<Tile> emptyTiles = new ArrayList<>(gameMap.getEmptyTiles());

	    if (player != null) {
	        emptyTiles.removeIf(tile -> tile.getRow() == player.getRow() && tile.getColumn() == player.getColumn());
	    }

	    for (int i = 0; i < NUM_ENEMIES; i++) {
	        if (emptyTiles.isEmpty()) {
	            System.out.println("Pas assez de tuiles vides pour les ennemis !");
	            break;
	        }

	        int randomIndex = r.nextInt(emptyTiles.size());
	        Tile randomTile = emptyTiles.remove(randomIndex);

	        Enemy enemy = new Enemy(getRandomEnemyType(), this);
	        enemy.setPosition(randomTile.getRow(), randomTile.getColumn());

	        enemies.add(enemy);
	        
	        if (controller != null) {
	            controller.bindCharacterToView(enemy);
	            enemy.animate();
	        }

	        enemy.healthProperty().addListener((obs, oldVal, newVal) -> {
	            if (newVal.intValue() <= 0) {
	                enemies.remove(enemy);
	                if (controller != null) {
	                    controller.updateEnemyCount(enemies.size());
	                }
	                checkGameEndConditions();
	            }
	        });
	    }
	}

	
	private String getRandomEnemyType() {
	    String[] enemyTypes = {"minotaur", "goblin", "punker", "rourke"};
	    return enemyTypes[r.nextInt(enemyTypes.length)];
	}
	
	public void moveCharacter(AbstractCharacter character, int newRow, int newColumn) {
	    if (newRow < 0 || newRow >= gameMap.getHeight() || newColumn < 0 || newColumn >= gameMap.getWidth()) {
	        return;
	    }

	    Tile targetTile = gameMap.get(newRow, newColumn);
	    if (targetTile.isEmpty()) { 
	        character.setPosition(newRow, newColumn);
	    }
	}
	
	public void moveUp(AbstractCharacter character) {
	    moveCharacter(character, character.getRow() - 1, character.getColumn());
	}

	public void moveDown(AbstractCharacter character) {
	    moveCharacter(character, character.getRow() + 1, character.getColumn());
	}

	public void moveLeft(AbstractCharacter character) {
	    moveCharacter(character, character.getRow(), character.getColumn() - 1);
	}

	public void moveRight(AbstractCharacter character) {
	    moveCharacter(character, character.getRow(), character.getColumn() + 1);
	}
	
	public void explode(int row, int column) {
		checkGameEndConditions();
		if (gameMap.isOnMap(row, column)) {
	        Tile tile = gameMap.get(row, column);
	        tile.explode();

	        if (player.getRow() == row && player.getColumn() == column) {
	            player.decHealth();
	        }
	        
	        for (Enemy enemy : enemies) {
	            if (enemy.getRow() == row && enemy.getColumn() == column) {
	                enemy.decHealth();
	            }
	        }
	    }
	}
	
	public void dropBomb(int index) {
	    if (index < 0 || index >= player.getPlayerBomb().size()) {
	        System.out.println("Indice de bombe invalide !");
	        return;
	    }

	    AbstractBomb bomb = player.getPlayerBomb().remove(index);
	    bomb.setPosition(player.getRow(), player.getColumn());

	    controller.displayBomb(bomb);

	    Timeline bombTimer = new Timeline(new KeyFrame(Duration.seconds(bomb.getDelay()), e -> bomb.explode()));
	    bombTimer.setCycleCount(1);
	    bombTimer.play();
	}

	public void dropBomb() {
	    dropBomb(0);
	}
	
	public List<Enemy> getEnemies() {
	    return enemies;
	}

	public boolean isGameWon() {
	    return enemies.stream().allMatch(e -> e.getHealth() <= 0) || enemies.isEmpty();
	}
	
	public boolean isGameLost() {
	    return player.getHealth() <= 0 || 
	           (player.getPlayerBomb().isEmpty() && !enemies.isEmpty() && enemies.stream().anyMatch(e -> e.getHealth() > 0));
	}
	
	private void checkGameEndConditions() {
	    if (isGameWon()) {
	        controller.endGame(true); // Victoire
	    } else if (isGameLost()) {
	        controller.endGame(false); // Défaite
	    }
	}
	
	public GameMap getGameMap() {
        return gameMap;
    }
}
