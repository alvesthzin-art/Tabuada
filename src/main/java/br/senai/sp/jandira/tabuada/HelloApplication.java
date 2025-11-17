package br.senai.sp.jandira.tabuada;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class HelloApplication extends Application {

    TextField textFieldfMultiplicando;
    TextField textFieldfMenorMultiplicador;
    TextField textFieldfMaiorMultiplicador;
    ListView listaTabuada;

    @Override
    public void start(Stage stage) throws IOException {

        //Definir tamanho da tela (stage)
        //stage.setWidth(500);
        stage.setHeight(600);
        stage.setTitle("Tabuada");

        //Controlando o fechamento ao clicar no fechar da janela
        stage.setOnCloseRequest(e -> {
            fecharPrograma();
            e.consume();

        });

        //Bloquear o redimensionamento da janela
        stage.setResizable(false);

        //Componente principal
        VBox root = new VBox();
        Scene scene = new Scene(root);

        //Criando Header
        VBox header = new VBox();
        header.setStyle("-fx-padding: 10; -fx-background-color: #9500cc");



        Label labelTitulo = new Label("Tabuada");
        labelTitulo.setStyle("-fx-text-fill: #fafafa; -fx-font-size: 24px; -fx-font-weight: Bold ");
        Label labelSubtitulo = new Label("Construa tabuadas sem limites!");
        labelSubtitulo.setStyle("-fx-text-fill: #fafafa; -fx-font-size: 14px;");

        header.getChildren().add(labelTitulo);
        header.getChildren().add(labelSubtitulo);

        // Criar Multiplicando
        // HBox multiplicandoBox = new HBox();
        GridPane gridFormulario = new GridPane();
        gridFormulario.setPadding(new Insets(20));
        gridFormulario.setVgap(10);
        gridFormulario.setHgap(10);
        Label labelMultiplicando = new Label("Multiplicando:");
        labelMultiplicando.setStyle("-fx-text-fill: #000000; -fx-font-size: 14px;");
        textFieldfMultiplicando = new TextField();

        Label labelMenorMultiplicador = new Label("Menor multiplicador:");
        textFieldfMenorMultiplicador = new TextField();


        Label labelMaiorMultiplicador = new Label("Maior multiplicador:");
        textFieldfMaiorMultiplicador = new TextField();


        gridFormulario.add(labelMultiplicando, 0, 0);
        gridFormulario.add(textFieldfMultiplicando, 1, 0);
        gridFormulario.add(labelMenorMultiplicador, 0, 1);
        gridFormulario.add(textFieldfMenorMultiplicador, 1, 1);
        gridFormulario.add(labelMaiorMultiplicador, 0, 2);
        gridFormulario.add(textFieldfMaiorMultiplicador, 1, 2);

        // Criar o componente de botões
        HBox boxBotoes = new HBox();
        boxBotoes.setAlignment(Pos.BOTTOM_RIGHT);
        boxBotoes.setPadding(new Insets(0, 20, 20, 20));
        boxBotoes.setSpacing(10);
        Button btnCalcular = new Button("Calcular");
        btnCalcular.setPrefWidth(100);
        btnCalcular.setOnAction(event -> {
            calcularTabuada();

        });

        Button btnLimpar = new Button("Limpar");
        btnLimpar.setPrefWidth(70);
        btnLimpar.setOnAction(event -> {
            limparFormulario();
        });

        Button btnSair = new Button("Sair");
        btnSair.setPrefWidth(70);
        btnSair.setOnAction(event -> {
            fecharPrograma();
        });

        // Adicionar os botões na boxBotões
        boxBotoes.getChildren().addAll(btnCalcular, btnLimpar, btnSair);

        // Adicionar um componente listView
        VBox boxResultado = new VBox(boxBotoes);
        boxResultado.setPadding(new Insets(0, 20, 20, 20));
        Label labelResultado = new Label("Resultado:");
        labelResultado.setStyle("-fx-text-fill: #0029ff; -fx-font-size: 18;-fx-font-weight: bold;");

        // Adicionar o ListView
        listaTabuada = new ListView();



        // Adicionar o label ao boxResultado
        boxResultado.getChildren().add(labelResultado);
        boxResultado.getChildren().add(listaTabuada);


        // Adicionar componentes ao root
        root.getChildren().addAll(header);
        root.getChildren().add(gridFormulario);
        root.getChildren().add(boxBotoes);
        root.getChildren().addAll(boxResultado);


        stage.setScene(scene);
        stage.show();

    }

        public void fecharPrograma(){
            Alert alertaFechar = new Alert(
                    Alert.AlertType.CONFIRMATION,
                    "Confirma a saida do sistema?",
                    ButtonType.YES,
                    ButtonType.NO
            );
            Optional<ButtonType> resposta = alertaFechar.showAndWait();
            if (resposta.isPresent() && resposta.get() == ButtonType.YES) {
                Platform.exit();
            }
        }

        public void limparFormulario(){
            textFieldfMultiplicando.setText("");
            textFieldfMenorMultiplicador.setText("");
            textFieldfMaiorMultiplicador.setText("");
            listaTabuada.getItems().clear();
            textFieldfMultiplicando.requestFocus();
        }

    public void calcularTabuada() {

        int multiplicando = Integer.parseInt(textFieldfMultiplicando.getText());
        int  menorMultiplicador = Integer.parseInt(textFieldfMenorMultiplicador.getText());
        int maiorMultiplicador = Integer.parseInt(textFieldfMaiorMultiplicador.getText());


        if(menorMultiplicador > maiorMultiplicador) {
            int auxiliar = menorMultiplicador;
            menorMultiplicador = maiorMultiplicador;
            maiorMultiplicador = auxiliar;
        }

        int tamanho = maiorMultiplicador - menorMultiplicador + 1;
        String[] tabuada = new String[tamanho];

        int contador = 0;
        while (contador < tamanho) {
            tabuada[contador] = textFieldfMultiplicando.getText();
            double produto = multiplicando * menorMultiplicador;
            tabuada[contador] = multiplicando + " X " + menorMultiplicador + "=" + produto;
            contador++;
            menorMultiplicador++;
        }

        listaTabuada.getItems().clear();
        listaTabuada.getItems().addAll(tabuada);

    }
}