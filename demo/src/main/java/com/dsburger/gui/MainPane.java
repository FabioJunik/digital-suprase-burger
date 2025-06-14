package com.dsburger.gui;

import javafx.scene.control.*;
import javafx.scene.layout.*;

public class MainPane extends BorderPane {


    public MainPane() {
        MenuBar menuBar = new MenuBar();
        Menu fileMenu = new Menu("Ficheiro");
        Menu helpMenu = new Menu("Ajuda");

        menuBar.getMenus().addAll(fileMenu, helpMenu);

        TabPane tabPane = new TabPane();
        tabPane.getTabs().addAll(
                new BurgerTab(),
                new BeverageTab(),
                new ReservationTab()
        );

        this.setTop(menuBar);
        this.setCenter(tabPane);
    }
}
