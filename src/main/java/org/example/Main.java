package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // Etiqueta donde se mostrará el texto escrito por el usuario
        Label etiqueta = new Label("Aquí aparecerá el texto introducido");

        // Campo de texto donde el usuario puede escribir
        TextField campoTexto = new TextField();
        campoTexto.setPromptText("Escribe un texto");

        // Botón que copiará el texto del campo a la etiqueta
        Button boton = new Button("Mostrar texto");

        // Evento que se ejecuta al pulsar el botón
        boton.setOnAction(event -> {
            String textoIntroducido = campoTexto.getText();
            etiqueta.setText(textoIntroducido);
        });

        // VBox organiza los elementos en vertical
        VBox root = new VBox(15);
        root.getChildren().addAll(etiqueta, campoTexto, boton);

        // Estilo para centrar los elementos y mejorar la presentación
        root.setStyle("-fx-alignment: center; -fx-padding: 20;");

        // Ajusto el tamaño del campo de texto
        campoTexto.setMaxWidth(250);

        // Creo la escena principal
        Scene scene = new Scene(root, 450, 250);

        // Configuro y muestro la ventana
        stage.setTitle("Ejercicio 8 - JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}