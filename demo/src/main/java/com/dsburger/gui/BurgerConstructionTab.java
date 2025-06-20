package com.dsburger.gui;

import com.dsburger.burger.BurgerType;
import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.image.*;
import javafx.geometry.*;
import com.dsburger.burger.*;
import com.dsburger.exceptions.*;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class BurgerConstructionTab extends Tab {
    private Burger currentBurger;
    private VBox burgerVisualization;
    private Label caloriesLabel, layersLabel, statusLabel;
    private ComboBox<Ingredient> oldIngredientCombo;
    private ComboBox<Ingredient> removeAllCombo;
    private Spinner<Integer> indexSpinner;

    public BurgerConstructionTab() {
        setText("Construir Hambúrguer");
        BorderPane root = new BorderPane();

        ComboBox<BurgerType> typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll(BurgerType.values());
        typeCombo.setPromptText("Selecione o tipo");

        burgerVisualization = new VBox(5);
        burgerVisualization.setAlignment(Pos.CENTER);
        updateBurgerVisualization(null);

        GridPane infoPanel = createInfoPanel();

        oldIngredientCombo = new ComboBox<>();
        oldIngredientCombo.setPromptText("Ingrediente atual");
        removeAllCombo = new ComboBox<>();

        GridPane operationPanel = createOperationPanel(typeCombo);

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

        Button createBtn = new Button("Criar Novo");
        Button addBtn = new Button("Adicionar Ingrediente");

        ComboBox<Ingredient> ingredientCombo = new ComboBox<>();
        ingredientCombo.getItems().addAll(Ingredient.values());

        addBtn.setDisable(true);
        ingredientCombo.setOnAction(event -> {
             if (ingredientCombo.getValue() != null) {
                 addBtn.setDisable(false);
             }
        });

        createBtn.setOnAction(e -> {
            try {
                setCurrentBurger(typeCombo.getValue().createBurger());
                updateUI();
            } catch (NullPointerException ex) {
                showAlert("Selecione um tipo de hambúrguer!");
            }
        });

        addBtn.setOnAction(e -> {
            if (currentBurger == null) {
                showAlert("Selecione um tipo de hambúrguer!");
                return;
            }

            try {
                currentBurger.add(ingredientCombo.getValue());
                updateIngredientCombo();
                updateUI();
            } catch (InvalidBurgerException | InvalidIngredientException ex) {
                showAlert(ex.getMessage());
            }
        });

        Button addMultipleBtn = new Button("Adicionar Múltiplos");
        addMultipleBtn.setOnAction(e -> openMultiIngredientDialog());

        Button replaceBtn = new Button("Substituir Ingrediente");
        ComboBox<Ingredient> newIngredientCombo = new ComboBox<>();
        newIngredientCombo.setPromptText("Novo ingrediente");

        newIngredientCombo.getItems().addAll(Ingredient.values());

        replaceBtn.setOnAction(e -> {
            try {
                currentBurger.replace( oldIngredientCombo.getValue(), newIngredientCombo.getValue());
                updateUI();
                showSuccess("Ingrediente substituído com sucesso!");
            } catch (InvalidIngredientException | InvalidBurgerException ex) {
                showAlert(ex.getMessage());
            }
        });

        Button removeTopBtn = new Button("Remover do Topo");
        removeTopBtn.setStyle("-fx-background-color: #FF6347; -fx-text-fill: white;");

        removeTopBtn.setOnAction(e -> {
            if (currentBurger == null) {
                showAlert("Crie um hambúrguer primeiro!");
                return;
            }
            try {
                currentBurger.remove();
                updateUI();
                showSuccess("Camada do topo removida!");
            } catch (InvalidBurgerException ex) {
                showAlert(ex.getMessage());
            }
        });

        Label indexLabel = new Label("Índice da camada:");
        this.indexSpinner = new Spinner<>(1, 10, 1);
        Button removeIndexBtn = new Button("Remover por Índice");
        removeIndexBtn.setStyle("-fx-background-color: #FF4500; -fx-text-fill: white;");

        removeIndexBtn.setOnAction(e -> {
            if (currentBurger == null) {
                showAlert("Crie um hambúrguer primeiro!");
                return;
            }
            try {
                int index = indexSpinner.getValue();
                currentBurger.remove(index);
                updateUI();
                showSuccess("Camada " + index + " removida!");
            } catch (InvalidBurgerException | IndexOutOfBoundsException ex) {
                showAlert(ex.getMessage());
            }
        });

        Label removeAllLabel = new Label("Remover todas as:");
        Button removeAllBtn = new Button("Remover Todas Ocorrências");
        removeAllBtn.setStyle("-fx-background-color: #DC143C; -fx-text-fill: white;");

        removeAllBtn.setOnAction(e -> {
            try {
                if (currentBurger == null) {
                    showAlert("Crie um hambúrguer primeiro!");
                    return;
                }

                Ingredient toRemove = removeAllCombo.getValue();
                if (toRemove == null) {
                    showAlert("Selecione um ingrediente para remover");
                    return;
                }

                int count = currentBurger.removeAll(toRemove);
                updateUI();
                showSuccess("Removidas " + count + " camadas de " + toRemove + "!");

            } catch (InvalidBurgerException ex) {
                showAlert(ex.getMessage());
            }
        });

        panel.addRow(0, createBtn, addBtn, ingredientCombo);
        panel.addRow(1, addMultipleBtn);
        panel.addRow(2, replaceBtn, oldIngredientCombo, newIngredientCombo);
        panel.addRow(3, removeTopBtn);
        panel.addRow(4, indexLabel, indexSpinner, removeIndexBtn);
        panel.addRow(5, removeAllLabel, removeAllCombo, removeAllBtn);

        return panel;
    }

    private void setCurrentBurger(Burger newBurger) {
        this.currentBurger = newBurger;
        updateIngredientCombo();
        updateUI();
    }

    private void updateIngredientCombo() {
        oldIngredientCombo.getItems().clear();
        removeAllCombo.getItems().clear();
        if (currentBurger != null) {
            oldIngredientCombo.getItems().addAll(currentBurger.getDistinctItems());
            removeAllCombo.getItems().addAll(currentBurger.getDistinctItems());
        }

        indexSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                1,
                currentBurger != null ? currentBurger.getLayers().size() : 1,
                1
        ));
    }

    private void openMultiIngredientDialog() {
        if (currentBurger == null) {
            showAlert("Crie um hambúrguer primeiro!");
            return;
        }

        Dialog<List<Ingredient>> dialog = new Dialog<>();
        dialog.setTitle("Adicionar Múltiplos Ingredientes");

        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        ListView<Ingredient> ingredientList = new ListView<>();
        ingredientList.getItems().addAll(Ingredient.values());
        ingredientList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        dialog.getDialogPane().setContent(
            new VBox(10, new Label("Selecione os ingredientes:"),
            ingredientList
        ));

        dialog.setResultConverter(buttonType -> {
            if (buttonType == ButtonType.OK) {
                return new ArrayList<>(ingredientList.getSelectionModel().getSelectedItems());
            }
            return null;
        });

        Optional<List<Ingredient>> result = dialog.showAndWait();
        result.ifPresent(ingredients -> {
            try {
                ingredients.forEach(ingredient -> {
                    currentBurger.add(ingredient);
                });
                updateUI();
            } catch (InvalidBurgerException | InvalidIngredientException ex) {
                showAlert(ex.getMessage());
            }
        });

        updateIngredientCombo();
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

    private void showSuccess(String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText(message);
        alert.show();
    }
}