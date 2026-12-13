package com.stvgym;

import com.stvgym.View.PlanView;

import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application{
    @Override
    public void start(Stage primaryStage) throws Exception {
        PlanView vista = new PlanView();

        primaryStage.setTitle("STV_GYM-Sistema de Gestion de Suscripciones");
        primaryStage.setScene(vista.crearEscena());
        primaryStage.show();

    }
    public static void main(String[] args) {
        launch(args);
    }
}
