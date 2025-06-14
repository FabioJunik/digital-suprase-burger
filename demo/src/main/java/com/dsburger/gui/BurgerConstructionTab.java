package com.dsburger.gui;

import com.dsburger.burger.BurgerType;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.image.*;
import javafx.geometry.*;
import com.dsburger.burger.*;
import com.dsburger.exceptions.*;

public class BurgerConstructionTab extends Tab {
    private Burger currentBurger;
    private VBox burgerVisualization;
    private Label caloriesLabel, layersLabel, statusLabel;

    public BurgerConstructionTab() {
        setText("Construir Hambúrguer");
        BorderPane root = new BorderPane();

        // 1. Seletor de Tipo
        ComboBox<BurgerType> typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll(BurgerType.values());
        typeCombo.setPromptText("Selecione o tipo");

        // 2. Visualização do Hambúrguer
        burgerVisualization = new VBox(5);
        burgerVisualization.setAlignment(Pos.CENTER);
        updateBurgerVisualization(null);

        // 3. Painel de Informações
        GridPane infoPanel = createInfoPanel();

        // 4. Painel de Operações
        GridPane operationPanel = createOperationPanel(typeCombo);

        // Layout
        VBox topPanel = new VBox(10, typeCombo, infoPanel);
        root.setTop(topPanel);
        root.setCenter(burgerVisualization);
        root.setBottom(operationPanel);

        setContent(root);
    }

    private GridPane createInfoPanel() {
        GridPane panel = new GridPane();
        panel.setHgap(10);
        panel.setVgap(5);

        caloriesLabel = new Label("Calorias: 0");
        layersLabel = new Label("Camadas: 0");
        statusLabel = new Label("Estado: Não criado");

        panel.addRow(0, new Label("Informações:"), caloriesLabel);
        panel.addRow(1, new Label("Camadas:"), layersLabel);
        panel.addRow(2, new Label("Status:"), statusLabel);

        return panel;
    }

    private GridPane createOperationPanel(ComboBox<BurgerType> typeCombo) {
        GridPane panel = new GridPane();
        panel.setHgap(10);
        panel.setVgap(10);

        // Operações Básicas
        Button createBtn = new Button("Criar Novo");
        Button addBtn = new Button("Adicionar Ingrediente");

        // Dropdown para ingredientes
        ComboBox<Ingredient> ingredientCombo = new ComboBox<>();
        ingredientCombo.getItems().addAll(Ingredient.values());

        addBtn.setDisable(true);
        ingredientCombo.setOnAction(event -> {
             if (ingredientCombo.getValue() != null) {
                 addBtn.setDisable(false);
             }
        });

        // Ações
        createBtn.setOnAction(e -> {
            try {
                currentBurger = typeCombo.getValue().createBurger();
                updateUI();
            } catch (NullPointerException ex) {
                showAlert("Selecione um tipo de hambúrguer!");
            }
        });


        addBtn.setOnAction(e -> {
            try {

                if (currentBurger == null) {
                    showAlert("Selecione um tipo de hambúrguer!");
                    return;
                }

                currentBurger.add(ingredientCombo.getValue());
                updateUI();
            } catch (InvalidBurgerException | InvalidIngredientException ex) {
                showAlert(ex.getMessage());
            }
        });

        // Layout
        panel.addRow(0, createBtn, addBtn, ingredientCombo);
        return panel;
    }

    private void updateBurgerVisualization(Burger burger) {
        burgerVisualization.getChildren().clear();

        if (burger == null) {
            burgerVisualization.getChildren().add(new Label("Nenhum hambúrguer criado"));
            return;
        }

        for (Ingredient ingredient : burger.getItems()) {

            ImageView layer = new ImageView(new Image(getClass().getResourceAsStream("/images/cheese.png")));
            layer.setFitWidth(150);
            layer.setPreserveRatio(true);
            burgerVisualization.getChildren().add(layer);
        }
    }

    private String getIngredientImagePath(Ingredient ingredient) {
        System.out.println("ingredients/" + ingredient.name().toLowerCase() + ".png");
        return "ingredients/" + ingredient.name().toLowerCase() + ".png";
    }

    private void updateUI() {
        updateBurgerVisualization(currentBurger);
        caloriesLabel.setText("Calorias: " + currentBurger.getCalories());
        layersLabel.setText("Camadas: " + currentBurger.getLayers());
        statusLabel.setText("Estado: " + (currentBurger.isBurgerOK() ? "Válido" : "Inválido"));
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(message);
        alert.show();
    }
}