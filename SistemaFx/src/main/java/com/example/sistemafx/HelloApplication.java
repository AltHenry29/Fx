package com.example.sistemafx;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import jdk.internal.icu.text.UnicodeSet;

import javax.swing.*;
import java.awt.*;

import static java.lang.Double.parseDouble;
import static java.lang.Integer.parseInt;
import static java.lang.String.format;
import static java.lang.String.valueOf;

public class HelloApplication extends Application {
    @Override
    public void start(Stage primaryStage){
        primaryStage.setTitle("Mi App JavaFX");
        primaryStage.show();

        Label lblMensaje = null;
        Label titulo = new Label("Hola Mundo");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        titulo.setTextFill(Color.web("#e94560"));
        lblMensaje.setText("Datos guardados");
        lblMensaje.setWrapText(true);

        TextField txtNombre;
        txtNombre = new TextField();
        txtNombre.setPromptText("Ej: Juan Perez");
        JComboBox<Object> txtResultado = null;
        txtResultado.setEditable(false);
        String v = txtNombre.getText().trim();
        txtNombre.clear();

        ComboBox<String> cmbCarrera;
        cmbCarrera = new ComboBox<>(FXCollections.observableArrayList("Sistemas","Medicina"));
        cmbCarrera.setPromptText("-- Seleccione --");
        String s = cmbCarrera.getValue();
        cmbCarrera.setValue(null);
        cmbCarrera.setMaxWidth(Double.MAX_VALUE);

        ListView<String> lista;
        lista = new ListView<>(FXCollections.observableArrayList("A","B","C"));
        lista.setPrefHeight(120);
        lista.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        String item = lista.getSelectionModel().getSelectedItem();
        ObservableList<String> sel = lista.getSelectionModel().getSelectedItems();
        UnicodeSet datos = null;
        datos.add(0);
        datos.clear();

        Button btn = new Button("Calcular");
        btn.setOnAction(e -> realizarCalculo());
        btn.setOnAction(e -> { System.out.println("OK"); });
        btn.setDisable(true);
        btn.setOnMouseEntered(e -> btn.setOpacity(0.8));

        java.awt.Label txtNumero1 = null;
        String texto = txtNumero1.getText().trim();
        if (texto.isEmpty()) {
            java.awt.Label lblMsg = null;lblMsg.setText("Campo vacio");
            return;
        }
        try { double n = parseDouble(texto); }
        catch (NumberFormatException ex) {  }
        double n1 = 0,n2=0, t=0,resultado = n1 + n2;
        Math.pow(n1,n2);
        Math.sqrt(t);
        txtResultado.setName(format("%.2f", resultado));

        parseInt("25");
        parseDouble("3.14");
        valueOf(42);
        format("%.2f", 3.14159);

        BorderPane bp = new BorderPane();
        Node panel = null;
        bp.setCenter(panel);
        VBox col = new VBox(10);
        col.setPadding(new Insets(15));
        HBox fila = new HBox(10);
        fila.setAlignment(Pos.CENTER);
        GridPane grid = new GridPane();
        Node label = null;
        //grid.add(label, col, fila);



        Label lblNombre = new Label("Nombre completo:");
        Label lblAnio = new Label("Año de nacimiento:");
        txtNombre.setPromptText("Ej: Ana García");
        TextField txtAnio = new TextField();
        txtAnio.setPromptText("Ej: 1998");
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.getChildren().addAll( lblNombre, txtNombre, lblAnio, txtAnio );

    }

    private void realizarCalculo() {
    }

    public static void main(String[] args) {
        launch(args);
    }
}