package ru.guu;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

// Интерфейс передаёт команды во ViewModel и не обращается к SQL.
public class View extends VBox {
    public View(ViewModel model) {
        setSpacing(12);
        setPadding(new Insets(18));
        Label heading = new Label("Список задач");
        heading.setStyle("-fx-font-size: 22px;");
        TextField title = new TextField();
        title.setPromptText("Название задачи");
        title.setId("title");
        Button add = new Button("Добавить");
        add.setId("add");
        add.setOnAction(e -> { if (model.add(title.getText())) title.clear(); });
        title.setOnAction(e -> add.fire());
        HBox input = new HBox(8, title, add);
        HBox.setHgrow(title, Priority.ALWAYS);
        ComboBox<String> filter = new ComboBox<>();
        filter.getItems().addAll("Все", "Выполненные", "Невыполненные");
        filter.setValue("Все");
        filter.setId("filter");
        filter.setOnAction(e -> model.filter(filter.getValue()));
        ListView<Task> list = new ListView<>(model.tasks);
        list.setId("tasks");
        list.setPlaceholder(new Label("Здесь пока нет задач"));
        list.setCellFactory(v -> new ListCell<>() {
            {
                setOnMouseClicked(e -> {
                    if (!isEmpty() && e.getButton() == MouseButton.PRIMARY) model.toggle(getItem());
                });
            }
            @Override
            protected void updateItem(Task task, boolean empty) {
                super.updateItem(task, empty);
                setGraphic(null);
                if (empty || task == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(task.title + (task.done ? " — Выполнено" : " — Не выполнено"));
                    setStyle("-fx-text-fill: #15231b; -fx-background-color: "
                            + (task.done ? "#bde5c8;" : "#f4bcbc;"));
                }
            }
        });
        Button delete = new Button("Удалить выбранную");
        delete.setId("delete");
        delete.setOnAction(e -> model.delete(list.getSelectionModel().getSelectedItem()));
        Label message = new Label();
        message.setWrapText(true);
        message.textProperty().bind(model.message);
        getChildren().addAll(heading, input, filter, list, delete, message,
                new Label("Клик по задаче меняет её статус"));
        VBox.setVgrow(list, Priority.ALWAYS);
    }
}
