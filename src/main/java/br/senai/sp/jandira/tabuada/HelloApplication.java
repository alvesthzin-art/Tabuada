package br.senai.sp.jandira.tabuada;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        // Definir o tamanho da tela (stage)
        stage.setWidth(500);
        stage.setHeight(500);

        // Componente principal da tela
        VBox root = new VBox();
        Scene scene = new Scene(root);

        // Cabeçalho da tela
        VBox header = new VBox();
        header.setStyle("-fx-padding: 10;-fx-background-color: purple");
        root.getChildren().addAll(header);


        // Adicionar um label ao header
        Label labelTitulo = new javafx.scene.control.Label("Tabuada");
        labelTitulo.setStyle("-fx-text-fill: white; -fx-font-size: 30;-fx-font-weight: Bold");
        Label labelSubtitulo = new Label("Construa tabuada sem limites");
        labelSubtitulo.setStyle("-fx-text-fill: white;-fx-font-size: 14");


        header.getChildren().add(labelTitulo);
        header.getChildren().add(labelSubtitulo);

        // Colocar o header no root
        root.getChildren().addAll(header);

        // Criar o multiplicando
        HBox multiplicandoBox = new HBox();
        multiplicandoBox.setStyle("-fx-padding: 10;-fx-background-color: white");
        Label labelMultiplicando = new Label("Multiplicando");
        TextField textFieldMultiplicando = new TextField();

        multiplicandoBox.getChildren().add(labelMultiplicando);
        multiplicandoBox.getChildren().add(textFieldMultiplicando);

        // colocamos o multiplicandoBox no root
        root.getChildren().add(multiplicandoBox);

        stage.setScene(scene);
        stage.setTitle("Tabuada");
        stage.show();
    }
}
