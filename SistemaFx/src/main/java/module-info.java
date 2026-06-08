module com.example.sistemafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.sistemafx to javafx.fxml;
    exports com.example.sistemafx;
}