package com.cramer._551_pokedex;

import com.cramer._551_pokedex.controller.MainController;
import com.cramer._551_pokedex.view.PokedexViewController;
import com.cramer._551_pokedex.view.ViewManager;
import com.cramer._551_pokedex.view.ViewType;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class Application extends javafx.application.Application {
    @Override
    public void start(Stage stage) throws IOException {

        Scene scene = new Scene(new Pane(), 900, 650);
        ViewManager viewManager = new ViewManager(scene);

        MainController mainController = new MainController(viewManager);
        mainController.showPokedex();

        stage.setTitle("PokéDex");
        stage.setScene(scene);
        stage.show();
    }
}
