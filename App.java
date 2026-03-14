package com.mybudg;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        System.out.println("Application starting...");
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/mybudg/splash.fxml"));
            // primariesStage.initStyle(StageStyle.UNDECORATED); // Temporarily commented for debugging
            primaryStage.setScene(new Scene(root));
            primaryStage.setTitle("MyBudg - Splash");
            primaryStage.show();
            System.out.println("Splash screen shown.");
        } catch (Exception e) {
            System.err.println("Error loading splash screen: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
