package com.example.accountabilitytrackergui;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;


public class HelloController {
    private final ProjectTracker projectTracker = new ProjectTracker();
    private Session currentSession = null;
    @FXML
    private VBox projectColumn;
    @FXML
    private VBox sessionColumn;
    @FXML
    private VBox descriptorColumn;


    @FXML
    protected void onAddProject() {
        Stage dialog = new Stage();
        dialog.setTitle("New Project");
        VBox layout = new VBox(10);
        Label nameLabel = new Label("Project Name:");
        TextField nameField = new TextField();
        Label descriptionLabel = new Label("Project Description:");
        TextField descriptionField = new TextField();
        Label timeLabel = new Label("Project Time:");
        TextField timeField = new TextField();
        Button confirmButton = new Button("Confirm");
        Button cancelButton = new Button("Cancel");

        layout.getChildren().addAll(nameLabel, nameField, descriptionLabel, descriptionField, timeLabel,  timeField, confirmButton, cancelButton);
        confirmButton.setOnAction(e -> {
            String name = nameField.getText();
            long time = Long.parseLong(timeField.getText());
            Project project = new Project(name,time);
            projectTracker.addProject(project);
            Label projectLabel = new Label(name);
            projectLabel.setStyle("-fx-text-fill: white; -fx-font-size: 15;");
            projectLabel.setOnMouseClicked(event -> showSession(project));
            projectColumn.getChildren().add(projectLabel);
            dialog.close();
        });
        cancelButton.setOnAction(e -> dialog.close());

        Scene dialogScene = new Scene(layout, 300, 250);
        dialog.setScene(dialogScene);
        dialog.show();
    }

    protected void showSession(Project project) {
        sessionColumn.getChildren().clear();
        Label header = new Label("Session");
        header.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-underline: true; -fx-background-color: #87ceeb");
        sessionColumn.getChildren().add(header);
        if(project.getSessions().isEmpty()) {
            Label sessionLabel = new Label("No sessions found. Please add a session first.");
            sessionLabel.setStyle("-fx-font-size: 18; -fx-text-fill: white;");
            sessionColumn.getChildren().add(sessionLabel);
        } else {
            for(Session session : project.getSessions()) {
                Label sessionLabel = new Label( session.getShortDescription() +  " - " + session.getDuration() + " s.");
                sessionLabel.setStyle("-fx-font-size: 18; -fx-text-fill: white;");
                sessionLabel.setOnMouseClicked(event -> showDetails(session));
                sessionColumn.getChildren().add(sessionLabel);
            }
        }
        Button addSession = new Button("Add Session");
        sessionColumn.getChildren().add(addSession);

        addSession.setOnAction(e -> {
            currentSession = new Session();
            project.addSession(currentSession);
            Label sessionInProgress = new Label("Session In Progress");
            sessionInProgress.setStyle("-fx-text-fill: white; -fx-font-size: 16;");
            sessionColumn.getChildren().add(sessionInProgress);
            Button endSession = new Button("End Session");
            sessionColumn.getChildren().add(endSession);

            endSession.setOnAction(event -> {
                Stage sessionDialog = new Stage();
                sessionDialog.setTitle("End Session");
                VBox layout = new VBox(10);
                Label userShortDescription = new Label ("What did you work on?");
                TextField userShortField = new TextField();
                Label userLongDescription = new Label("In-depth description:");
                TextField userLongField = new TextField();
                Button confirmButton = new Button("Confirm");
                layout.getChildren().addAll(userShortDescription, userShortField, userLongField, userLongDescription, confirmButton);

                confirmButton.setOnAction(event1 -> {
                    String userShortDesc = userShortField.getText();
                    String userLongDesc = userLongField.getText();
                    currentSession.stopSession(userShortDesc, userLongDesc);
                    sessionDialog.close();
                    sessionColumn.getChildren().remove(sessionInProgress);
                    sessionColumn.getChildren().remove(endSession);
                    long sessionDuration = currentSession.getDuration();
                    Label sessionDescAndDuration = new Label(userShortDesc + " - " + sessionDuration + "s.");
                    sessionDescAndDuration.setStyle("-fx-font-size: 16; -fx-background-color: #87ceeb;");
                    sessionDescAndDuration.setWrapText(true);
                    Session finishedSession = currentSession;
                    sessionDescAndDuration.setOnMouseClicked(event2 -> showDetails(finishedSession));
                    sessionColumn.getChildren().add(sessionDescAndDuration);
                    currentSession = null;
                });
                Scene dialogScene = new Scene(layout, 300, 250);
                sessionDialog.setScene(dialogScene);
                sessionDialog.show();
            });
        });
    }

    protected void showDetails(Session session) {
        descriptorColumn.getChildren().clear();
        Label headerTitle = new Label("Descriptor");
        headerTitle.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-underline: true; -fx-background-color: #90ee90");
        Label headerMessage = new Label("Here's what you did this session:");
        headerMessage.setStyle("-fx-text-fill: white;");
        Label longDesc = new Label(session.getLongDescription());
        longDesc.setWrapText(true);
        longDesc.setStyle("-fx-text-fill: white;");
        descriptorColumn.getChildren().addAll(headerTitle, headerMessage, longDesc);
    }

    public ProjectTracker getProjectTracker() {
        return projectTracker;
    }

    @FXML
    public void initialize() throws IOException {
        try {
            ArrayList<Project> loadedProjects = DataLoader.loadProjects();
            for (Project project : loadedProjects) {
                projectTracker.addProject(project);
                Label projectName = new Label(project.getName());
                projectName.setStyle("-fx-text-fill: white; -fx-font-size: 15;");
                projectName.setOnMouseClicked(event -> showSession(project));
                projectColumn.getChildren().add(projectName);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

