package com.cramer._551_pokedex.view;

import com.cramer._551_pokedex.controller.MainController;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;

public class PokedexViewController implements NavigableViewController {

    private MainController mainController;

    @FXML
    private FlowPane pokemonContainer;

    private final String[][] pokemonList = {
            {"1", "Bisasam", "Pflanze / Gift"},
            {"4", "Glumanda", "Feuer"},
            {"7", "Schiggy", "Wasser"},
            {"25", "Pikachu", "Elektro"},
            {"39", "Pummeluff", "Normal / Fee"},
            {"52", "Mauzi", "Normal"},
            {"133", "Evoli", "Normal"},
            {"143", "Relaxo", "Normal"},
            {"150", "Mewtu", "Psycho"}
    };

    @Override
    public void setMainController(MainController mainController){
        this.mainController = mainController;
    }

    public void loadPokemon(){
        for (String[] pokemon : pokemonList){
            Button pokemonTile = createPokemonTile(pokemon);
            pokemonContainer.getChildren().add(pokemonTile);
        }
    }

    private Button createPokemonTile(String[] pokemonData){
        int id = Integer.parseInt(pokemonData[0]);
        String name = pokemonData[1];
        String type = pokemonData[2];

        Button pokemonTile = new Button(
                String.format("#%03d%n%s", id, name)
        );

        pokemonTile.setPrefSize(150, 100);

        pokemonTile.setStyle(
                "-fx-font-size: 15px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-color: #f0f3f6;" +
                        "-fx-background-radius: 10;" +
                        "-fx-border-color: #d7dce2;" +
                        "-fx-border-radius: 10;" +
                        "-fx-cursor: hand;"
        );

        pokemonTile.setOnAction(event ->
                showPokemonDetails(name, type)
        );

        return pokemonTile;
    }

    private void showPokemonDetails(String name, String type){
        mainController.showDetails(name, type);
    }

}
