package com.cramer._551_pokedex.view;

public enum ViewType {

    POKEDEX("/com/cramer/_551_pokedex/pokedex-view.fxml"),
    DETAIL("/com/cramer/_551_pokedex/detail-view.fxml");

    private final String path;

    ViewType(String path){
        this.path = path;
    }

    public String getPath(){
        return path;
    }
}
