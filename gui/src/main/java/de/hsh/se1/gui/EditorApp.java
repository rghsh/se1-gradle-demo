package de.hsh.se1.gui;

import de.hsh.se1.app.TextService;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.nio.file.Path;
import java.nio.file.Paths;

public class EditorApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
		String fileName = getParameters()
			.getNamed()
			.getOrDefault("file", "text.txt");
		
        Path file = Paths.get(fileName);

        TextService service =
                new TextService(file);

        TextArea textArea = new TextArea();
        textArea.setText(service.loadText());

        Button save = new Button("Save");

        save.setOnAction(event -> {
            try {
                service.saveText(textArea.getText());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        BorderPane root = new BorderPane();
        root.setCenter(textArea);
        root.setBottom(save);

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("JavaFX Text Editor");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
		launch(args);
    }
}