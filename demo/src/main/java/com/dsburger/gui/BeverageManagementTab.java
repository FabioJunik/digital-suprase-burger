package com.dsburger.gui;

import com.dsburger.beverage.*;
import com.dsburger.exceptions.InvalidDrinkException;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.*;
import javafx.scene.paint.*;
import javafx.geometry.*;
import javafx.util.Duration;
import javafx.animation.*;

import java.util.List;
import java.util.Optional;

public class BeverageManagementTab extends Tab {
    private final CircularBeverageQueue beverageQueue;
    private final Pane beltVisualization;
    private final Label nextBeverageLabel;

    public BeverageManagementTab(int beltSize) {
        setText("Gestão de Bebidas");
        this.beverageQueue = new CircularBeverageQueue(beltSize);

        BorderPane root = new BorderPane();

        GridPane controlPanel = createControlPanel();

        beltVisualization = createBeltVisualization();

        nextBeverageLabel = new Label("Próxima bebida: Nenhuma");
        nextBeverageLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        VBox infoBox = new VBox(10, nextBeverageLabel);
        infoBox.setPadding(new Insets(10));
        infoBox.setAlignment(Pos.CENTER);

        root.setTop(controlPanel);
        root.setCenter(beltVisualization);
        root.setBottom(infoBox);

        setContent(root);
        updateVisualization();
    }

    private GridPane createControlPanel() {
        GridPane panel = new GridPane();
        panel.setHgap(10);
        panel.setVgap(10);
        panel.setPadding(new Insets(10));

        ComboBox<BeverageType> typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll(BeverageType.values());
        typeCombo.setPromptText("Tipo de bebida");

        ComboBox<String> flavorCombo = new ComboBox<>();
        flavorCombo.getItems().addAll("Laranja", "Limão");
        flavorCombo.setDisable(true);
        CheckBox dietCheckBox = new CheckBox("Sem açúcar?");
        dietCheckBox.setDisable(true);

        typeCombo.valueProperty().addListener((obs, old, newType) -> {
            flavorCombo.setDisable(newType != BeverageType.SODA);
            dietCheckBox.setDisable(newType != BeverageType.SODA);
        });

        Button addBtn = new Button("Adicionar Bebida");
        addBtn.setOnAction(e -> {
            try {
                Beverage beverage = createBeverage(
                    typeCombo.getValue(),
                    flavorCombo.getValue(),
                    dietCheckBox.isSelected()
                );
                beverageQueue.add(beverage);
                updateVisualization();
            } catch (InvalidDrinkException ex) {
                showAlert(ex.getMessage());
            }
        });

        Button removeBtn = new Button("Servir Próxima Bebida");
        removeBtn.setOnAction(e -> {
            if (beverageQueue.isEmpty()) {
                showAlert("O tapete de bebidas está vazio!");
                return;
            }

            Beverage served = beverageQueue.remove();
            updateVisualization();
            showSuccess("Servida: " + served);
        });

        panel.addRow(0, new Label("Tipo:"), typeCombo);
        panel.addRow(1, new Label("Sabor:"), flavorCombo);
        panel.addRow(2, new Label("Opções:"), dietCheckBox);
        panel.addRow(3, addBtn, removeBtn);

        return panel;
    }

    private Pane createBeltVisualization() {
        TilePane beltPane = new TilePane();
        beltPane.setPrefColumns(beverageQueue.capacity() / 2);
        beltPane.setPrefRows(2);
        beltPane.setHgap(10);
        beltPane.setVgap(10);
        beltPane.setPadding(new Insets(20));

        for (int i = 0; i < beverageQueue.capacity(); i++) {
            StackPane slot = createBeltSlot(i);
            beltPane.getChildren().add(slot);
        }

        return beltPane;
    }

    private StackPane createBeltSlot(int position) {
        StackPane slot = new StackPane();
        slot.setPrefSize(80, 80);
        slot.setStyle("-fx-border-color: #999; -fx-border-radius: 5;");

        // LED de início/fim
        if (position == 0) {
            Circle led = new Circle(5, Color.GREEN);
            StackPane.setAlignment(led, Pos.TOP_LEFT);
            slot.getChildren().add(led);
        } else if (position == beverageQueue.capacity() - 1) {
            Circle led = new Circle(5, Color.RED);
            StackPane.setAlignment(led, Pos.TOP_RIGHT);
            slot.getChildren().add(led);
        }

        return slot;
    }

    private Beverage createBeverage(BeverageType type, String flavor, boolean isDiet)
            throws InvalidDrinkException {
        switch (type) {
            case WATER:
                return new Water();
            case SODA:
                if (flavor == null) throw new InvalidDrinkException("Selecione um sabor");
                return new Soda(flavor, isDiet);
            case JUICE:
                return new Juice();
            default:
                throw new InvalidDrinkException("Tipo de bebida inválido");
        }
    }

    private void updateVisualization() {
        beltVisualization.getChildren().forEach(slot -> {
            if (slot instanceof StackPane) {
                ((StackPane)slot).getChildren().removeIf(node -> node instanceof ImageView);
            }
        });

        List<Beverage> beverages = beverageQueue.getAll();
        for (int i = 0; i < beverages.size(); i++) {
            Beverage beverage = beverages.get(i);
            int position = (beverageQueue.getStartIndex() + i) % beverageQueue.capacity();

            StackPane slot = (StackPane) beltVisualization.getChildren().get(position);
            Image im = new Image(getClass().getResourceAsStream(getBeverageImage(beverage)));
            ImageView iv = new ImageView(im);

            iv.setImage(im);
            iv.setFitWidth(60);
            iv.setPreserveRatio(true);
            slot.getChildren().add(iv);
        }

        nextBeverageLabel.setText("Próxima bebida: " +(beverageQueue.isEmpty() ? "Nenhuma" : beverageQueue.peek()));
    }

    private String getBeverageImage(Beverage beverage) {
        return "/cheese.png";

//        String base = "/images/beverages/";
//        if (beverage instanceof Soda) {
//            Soda soda = (Soda) beverage;
//            return base + "soda_" + soda.getFlavor().toLowerCase() +
//                    (soda.isDiet() ? "_diet" : "") + ".png";
//        }
//        return base + beverage.getClass().getSimpleName().toLowerCase() + ".png";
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