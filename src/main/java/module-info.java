module proyectoBD {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens proyectoBD to javafx.fxml;  // ← permite acceso al paquete
    exports proyectoBD;

}
