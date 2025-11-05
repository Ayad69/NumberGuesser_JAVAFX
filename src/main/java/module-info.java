module src.numberguesser {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires jdk.compiler;
    requires java.desktop;

    opens src.numberguesser to javafx.fxml;
    exports src.numberguesser;
}