package com.cramer._551_pokedex.view;

import com.cramer._551_pokedex.controller.MainController;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DetailViewController implements NavigableViewController{

    private MainController mainController;

    @FXML
    private Label nameLabel;

    @FXML
    private Label typeLabel;

    @Override
    public void setMainController(MainController mainController){
        this.mainController = mainController;
    }

    @FXML
    private void showPokedex(){
        mainController.showPokedex();
    }

    public void showPokemon(String name, String type){
        nameLabel.setText(name);
        typeLabel.setText(type);
    }
}
