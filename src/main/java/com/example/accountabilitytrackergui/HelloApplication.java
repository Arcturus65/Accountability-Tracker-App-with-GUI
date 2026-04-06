package com.example.accountabilitytrackergui;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Productivity Tracker");
        stage.setScene(scene);
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
        stage.show();
        HelloController controller = fxmlLoader.getController();
        stage.setOnCloseRequest(e -> {
            try {
                DataSaver.projectWriter(controller.getProjectTracker());
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });
    }
}
