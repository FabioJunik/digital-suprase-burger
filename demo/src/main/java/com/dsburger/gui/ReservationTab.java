package com.dsburger.gui;

import com.dsburger.reversation.Board;
import com.dsburger.reversation.Reservation;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.Optional;

public class ReservationTab extends Tab {
    private final Board board;
    private GridPane gridVisualization;

    public ReservationTab() {
        super("Reservas");
        this.board = new Board(15, 10); // Tamanho médio
        this.gridVisualization = createBoardVisualization();

        VBox controlPanel = createControlPanel();
        BorderPane root = new BorderPane();
        root.setCenter(gridVisualization);
        root.setRight(controlPanel);

        setContent(root);
    }

    private GridPane createBoardVisualization() {
        GridPane grid = new GridPane();
        grid.setGridLinesVisible(true);

        for (int row = 0; row < board.getLength(); row++) {
            for (int col = 0; col < board.getWidth(); col++) {
                StackPane cell = new StackPane();
                cell.setPrefSize(30, 30);

                Rectangle bg = new Rectangle(30, 30);

                if (board.isMainTable(row, col)) {
                    bg.setFill(Color.RED);    // Mesa principal
                } else if (board.isWalkway(row, col)) {
                    bg.setFill(Color.LIGHTBLUE); // Espaço de circulação
                } else {
                    bg.setFill(Color.LIGHTGREEN); // Disponível
                }

                cell.getChildren().add(bg);

                // Mostra código da reserva nas mesas principais
                if (board.isMainTable(row, col)) {
                    Label label = new Label(board.getReservationCode(row, col));
                    label.setTextFill(Color.WHITE);
                    cell.getChildren().add(label);
                }

                grid.add(cell, col, row);
            }
        }
        return grid;
    }

    private VBox createControlPanel() {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(10));

        // Controles básicos
        TextField clientNameField = new TextField();
        clientNameField.setPromptText("Nome do cliente");

        Spinner<Integer> peopleSpinner = new Spinner<>(1, 20, 2);

        Button addButton = new Button("Adicionar Reserva");
        addButton.setOnAction(e -> {
            try {
                Reservation res = board.addReservation(peopleSpinner.getValue());
                if (res == null) {
                    showAlert("Não há espaço disponível para esta reserva");
                    return;
                }

                updateVisualization();
                showSuccess("Reserva " + res.getCode() + " adicionada!");

            } catch (Exception ex) {
                showAlert("Erro: " + ex.getMessage());
            }
        });

        TextField cancelCodeField = new TextField();
        cancelCodeField.setPromptText("Código da reserva");

        Button cancelButton = new Button("Cancelar Reserva");
        cancelButton.setStyle("-fx-background-color: #ff6b6b; -fx-text-fill: white;");
        cancelButton.setOnAction(e -> {
            String code = cancelCodeField.getText().trim();
            if (code.isEmpty()) {
                showAlert("Digite o código da reserva");
                return;
            }

            if (board.cancelReservation(code)) {
                updateVisualization();
                showSuccess("Reserva " + code + " cancelada com sucesso!");
                cancelCodeField.clear();
            } else {
                showAlert("Reserva não encontrada com código: " + code);
            }
        });

        Button clearAllButton = new Button("Limpar Todas as Reservas");
        clearAllButton.setStyle("-fx-background-color: #ff7675; -fx-text-fill: white;");
        clearAllButton.setOnAction(e -> confirmAndClearAll());

        panel.getChildren().addAll(
                new Label("Nome do Cliente:"), clientNameField,
                new Label("Número de Pessoas:"), peopleSpinner,
                addButton,
                new Label("Cancelar Reserva:"),
                cancelCodeField,
                cancelButton,
                clearAllButton
        );
        return panel;
    }

    private void updateVisualization() {
        VBox controlPanel = createControlPanel();
        BorderPane root = new BorderPane();
        root.setCenter(createBoardVisualization());
        root.setRight(controlPanel);
        setContent(root);
    }

    private void confirmAndClearAll() {
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmar Limpeza");
        confirmation.setHeaderText("Tem certeza que deseja remover TODAS as reservas?");
        confirmation.setContentText("Esta ação não pode ser desfeita.");

        Optional<ButtonType> result = confirmation.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            board.clearAllReservations();
            updateVisualization();
            showSuccess("Todas as reservas foram removidas.");
        }
    }

    private void showAlert(String message) {
        new Alert(Alert.AlertType.ERROR, message).show();
    }

    private void showSuccess(String message) {
        new Alert(Alert.AlertType.INFORMATION, message).show();
    }
}