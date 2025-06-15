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

        // 1. Painel de Controle
        GridPane controlPanel = createControlPanel();

        // 2. Visualização do Tapete
        beltVisualization = createBeltVisualization();

        // 3. Informações da Próxima Bebida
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

        // Seletor de tipo de bebida
        ComboBox<BeverageType> typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll(BeverageType.values());
        typeCombo.setPromptText("Tipo de bebida");

        // Controles específicos para Soda
        ComboBox<String> flavorCombo = new ComboBox<>();
        flavorCombo.getItems().addAll("Laranja", "Limão");
        flavorCombo.setDisable(true);
        CheckBox dietCheckBox = new CheckBox("Diet?");
        dietCheckBox.setDisable(true);

        // Mostra/oculta controles com base no tipo selecionado
        typeCombo.valueProperty().addListener((obs, old, newType) -> {
            flavorCombo.setDisable(newType != BeverageType.SODA);
            dietCheckBox.setDisable(newType != BeverageType.SODA);
        });

        // Botão para adicionar bebida
        Button addBtn = new Button("Adicionar Bebida");
        addBtn.setOnAction(e -> {
            try {
                Beverage beverage = createBeverage(
                        typeCombo.getValue(),
                        flavorCombo.getValue(),
                        dietCheckBox.isSelected()
                );
                beverageQueue.add(beverage);
                animateAddition(beverage);
                updateVisualization();
            } catch (InvalidDrinkException ex) {
                showAlert(ex.getMessage());
            }
        });

        // Botão para remover bebida
        Button removeBtn = new Button("Servir Próxima Bebida");
        removeBtn.setOnAction(e -> {
            if (!beverageQueue.isEmpty()) {
                Beverage served = beverageQueue.remove();
                animateRemoval(served);
                updateVisualization();
                showSuccess("Servida: " + served);
            } else {
                showAlert("O tapete de bebidas está vazio!");
            }
        });

        // Layout
        panel.addRow(0, new Label("Tipo:"), typeCombo);
        panel.addRow(1, new Label("Sabor:"), flavorCombo);
        panel.addRow(2, new Label("Opções:"), dietCheckBox);
        panel.addRow(3, addBtn, removeBtn);

        return panel;
    }

    private Pane createBeltVisualization() {
        // Layout circular em 2 linhas
        TilePane beltPane = new TilePane();
        beltPane.setPrefColumns(beverageQueue.capacity() / 2);
        beltPane.setPrefRows(2);
        beltPane.setHgap(10);
        beltPane.setVgap(10);
        beltPane.setPadding(new Insets(20));

        // Cria slots vazios inicialmente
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
                return new Juice(); // Sequência automática
            default:
                throw new InvalidDrinkException("Tipo de bebida inválido");
        }
    }

    private void updateVisualization() {
        // Limpa todos os slots
        beltVisualization.getChildren().forEach(slot -> {
            if (slot instanceof StackPane) {
                ((StackPane)slot).getChildren().removeIf(node -> node instanceof ImageView);
            }
        });

        // Atualiza com as bebidas atuais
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

        // Atualiza label da próxima bebida
        nextBeverageLabel.setText("Próxima bebida: " +
                (beverageQueue.isEmpty() ? "Nenhuma" : beverageQueue.peek()));
    }

    private void animateAddition(Beverage beverage) {
        int position = (beverageQueue.getEndIndex() - 1 + beverageQueue.capacity()) % beverageQueue.capacity();
        StackPane slot = (StackPane) beltVisualization.getChildren().get(position);

        Image im = new Image(getClass().getResourceAsStream(getBeverageImage(beverage)));
        ImageView iv = new ImageView(im);
        iv.setImage(im);

        iv.setFitWidth(60);
        iv.setPreserveRatio(true);
        iv.setOpacity(10);
        slot.getChildren().add(iv);

        FadeTransition ft = new FadeTransition(Duration.millis(500), iv);
        ft.setToValue(1);
        ft.play();
    }

    private void animateRemoval(Beverage beverage) {
        StackPane slot = (StackPane) beltVisualization.getChildren().get(beverageQueue.getStartIndex());
        Optional<ImageView> beverageImage = slot.getChildren().stream()
                .filter(node -> node instanceof ImageView)
                .map(node -> (ImageView)node)
                .findFirst();

        if (beverageImage.isPresent()) {
            FadeTransition ft = new FadeTransition(Duration.millis(300), beverageImage.get());
            ft.setToValue(0);
            ft.setOnFinished(e -> slot.getChildren().remove(beverageImage.get()));
            ft.play();
        }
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