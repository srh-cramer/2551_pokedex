package com.cramer._551_pokedex.controller;

import com.cramer._551_pokedex.view.DetailViewController;
import com.cramer._551_pokedex.view.PokedexViewController;
import com.cramer._551_pokedex.view.ViewManager;
import com.cramer._551_pokedex.view.ViewType;

public class MainController {

    private final ViewManager viewManager;

    public MainController(ViewManager viewManager){
        this.viewManager = viewManager;
    }

    public void showPokedex(){
        PokedexViewController pokedexViewController =
                viewManager.showView(ViewType.POKEDEX, PokedexViewController.class);
        pokedexViewController.setMainController(this);
        pokedexViewController.loadPokemon();
    }

    public void showDetails(String name, String type){
        DetailViewController detailViewController =
                viewManager.showView(ViewType.DETAIL, DetailViewController.class);
        detailViewController.setMainController(this);
        detailViewController.showPokemon(name, type);
    }
}
