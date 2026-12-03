module whackamoleproject {
    requires javafx.controls;
    requires javafx.fxml;

    opens whackamoleproject to javafx.fxml;
    exports whackamoleproject;
}
