module com.cramer._551_pokedex {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens com.cramer._551_pokedex to javafx.fxml;
    exports com.cramer._551_pokedex;
}