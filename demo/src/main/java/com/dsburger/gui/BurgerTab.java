package com.dsburger.gui;

import com.dsburger.burger.BurgerType;
import com.dsburger.burger.*;
import com.dsburger.exceptions.InvalidBurgerException;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class BurgerTab extends Tab {
    public BurgerTab() {
        setText("Hambúrgueres");

        VBox content = new VBox(10);
        ComboBox<BurgerType> typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll(BurgerType.values());

        ListView<Ingredient> ingredientList = new ListView<>();

        Button addButton = new Button("Adicionar");

        addButton.setOnAction(e -> {
            try {


                BurgerType selectedType = typeCombo.getValue();
                System.out.println("SELECTED "+ selectedType);
                Burger buger = new CheeseBurger();
                buger.add(ingredientList.getSelectionModel().getSelectedItem());



                showSuccess("Ingrediente adicionado com sucesso!");
            } catch (InvalidBurgerException ex) {
                showError(ex.getMessage());
            }
        });

        content.getChildren().addAll(
                new Label("Tipo de Hambúrguer:"), typeCombo,
                new Label("Ingredientes:"), ingredientList,
                addButton
        );

        setContent(content);
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(message);
        alert.show();
    }

    private void showSuccess(String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText(message);
        alert.show();
    }
}
