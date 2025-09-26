/**
 * Ce logiciel est distribué à des fins éducatives.
 *
 * Il est fourni "tel quel", sans garantie d'aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d'adéquation
 * à un usage particulier et d'absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d'auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d'un contrat, d'un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d'autres éléments du logiciel.
 *
 * (c) 2022-2025 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */
package fr.univartois.butinfo.ihm.model;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.IntegerBinding;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * la classe Player représente le personnage du joueur qui utilise l'application.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public class Player extends AbstractCharacter {
	
	private final int NB_BOMB_MAX = 20;
	
	ObservableList<AbstractBomb> playerBomb;
	
	
	
	
    /**
     * Construit un nouveau Player.
     */
    public Player(Bomberman facade) {
        super(3, facade);
        playerBomb = FXCollections.observableArrayList();
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.ihm.bomberman.model.AbstractCharacter#getName()
     */
    @Override
    public String getName() {
        return "guy";
    }
    
    public ObservableList<AbstractBomb> getPlayerBomb(){
		return playerBomb;
	}
    
    public void removeBomb(int i) {
        if (i >= 0 && i < playerBomb.size()) {
            playerBomb.remove(i);
        }
    }

    
    public void addBomb() {
        for (int i = 0; i < NB_BOMB_MAX; i++) {
            if (i < 5) {
                playerBomb.add(new Bomb(getFacade()));
            } else if (i < 10){
                playerBomb.add(new LargeBomb(getFacade()));
            } else if (i < 15) {
                playerBomb.add(new ColumnBomb(getFacade()));
            } else {
                playerBomb.add(new RowBomb(getFacade()));
            }
        }
    }

    
    public IntegerBinding sizeBomb() {
        return Bindings.size(playerBomb);
    }

    public void decHealth() {
        super.decHealth();
    }

}
