module com.cramer._551_pokedex {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.desktop;
    requires jdk.compiler;

    opens com.cramer._551_pokedex to javafx.fxml;
    exports com.cramer._551_pokedex;

    exports com.cramer._551_pokedex.controller;

    opens com.cramer._551_pokedex.view;
    exports com.cramer._551_pokedex.view to javafx.fxml;
}