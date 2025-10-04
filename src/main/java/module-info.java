module com.calculadora {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    opens com.calculadora to javafx.fxml;
    opens com.controller to javafx.fxml;
    exports com.calculadora;
}
