module org.iesalandalus.programacion.gestionusuarios {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.iesalandalus.programacion.gestionusuarios to javafx.fxml;
    exports org.iesalandalus.programacion.gestionusuarios;
}