package com.dsburger;

import com.dsburger.gui.BeverageManagementTab;
import com.dsburger.gui.BurgerConstructionTab;

import com.dsburger.gui.ReservationTab;
import javafx.application.Application;

import javafx.scene.Scene;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

public class AppStart extends Application {
    @Override
    public void start(Stage primaryStage) {
        TabPane tabPane = new TabPane();

        // Abas do sistema
        tabPane.getTabs().addAll(
            new BurgerConstructionTab(),
            new BeverageManagementTab(10),
            new ReservationTab()
        );

        Scene scene = new Scene(tabPane, 900, 600);

        // scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Digital Surprise Burger - Dashboard");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
