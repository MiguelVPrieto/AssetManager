package com.example.assetmanager.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;

public class ViewManager {
    private static Scene scene;

    // Method for referencing current Scene
    public static void setScene(Scene scene) {
        ViewManager.scene = scene;
    }

    // Method for changing view
    public static void switchView(String fxml) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                ViewManager.class.getResource("/com/example/assetmanager/views/" + fxml)
        );

        Parent root = loader.load();
        scene.setRoot(root);
    }
}
