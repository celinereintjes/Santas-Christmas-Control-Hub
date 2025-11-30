package app;

import app.controller.GiftController;
import app.controller.LightShowController;
import app.controller.TreeController;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/**
 * JavaFX entry point for the Santa application
 */
public class SantaApp extends Application {
    
    private Stage primaryStage;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        primaryStage.setTitle("SANTAS CHRISTMAS CONTROL HUB");
        
        showHomePage();
        primaryStage.show();
    }
    
    private void showHomePage() {
        // Title
        Label title = new Label("SANTAS CHRISTMAS CONTROL HUB");
        title.getStyleClass().add("home-title");
        
        // Subtitle
        Label subtitle = new Label("Manage your festive activities");
        subtitle.getStyleClass().add("home-subtitle");
        
        // Create stylish buttons
        Button giftsBtn = createMenuButton("🎁", "Gift Manager", "Manage gifts for children");
        Button lightsBtn = createMenuButton("✨", "Light Show", "Control Christmas lights");
        Button treesBtn = createMenuButton("🎄", "Tree Generator", "Generate Christmas trees");
        
        // Button actions
        giftsBtn.setOnAction(e -> switchToController(new GiftController()));
        lightsBtn.setOnAction(e -> switchToController(new LightShowController()));
        treesBtn.setOnAction(e -> switchToController(new TreeController()));
        
        // Layout
        VBox titleBox = new VBox(10, title, subtitle);
        titleBox.setAlignment(Pos.CENTER);
        
        VBox buttonBox = new VBox(20, giftsBtn, lightsBtn, treesBtn);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(30, 0, 0, 0));
        
        VBox root = new VBox(40, titleBox, buttonBox);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.getStyleClass().add("home-page");
        
        Scene scene = new Scene(root, 600, 500);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        primaryStage.setScene(scene);
    }
    
    private Button createMenuButton(String icon, String title, String description) {
        Label iconLabel = new Label(icon);
        iconLabel.getStyleClass().add("menu-icon");
        
        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("menu-title");
        
        Label descLabel = new Label(description);
        descLabel.getStyleClass().add("menu-description");
        
        VBox textBox = new VBox(5, titleLabel, descLabel);
        textBox.setAlignment(Pos.CENTER_LEFT);
        
        HBox content = new HBox(20, iconLabel, textBox);
        content.setAlignment(Pos.CENTER_LEFT);
        content.setPadding(new Insets(15, 25, 15, 25));
        
        Button button = new Button();
        button.setGraphic(content);
        button.getStyleClass().add("menu-button");
        
        return button;
    }
    
    private void switchToController(Object controller) {
        Pane view = null;
        
        if (controller instanceof GiftController) {
            view = ((GiftController) controller).getView();
        } else if (controller instanceof LightShowController) {
            view = ((LightShowController) controller).getView();
        } else if (controller instanceof TreeController) {
            view = ((TreeController) controller).getView();
        }
        
        if (view != null) {
            // Add home button
            Button homeBtn = new Button("🏠 Home");
            homeBtn.getStyleClass().add("home-button");
            homeBtn.setOnAction(e -> showHomePage());
            
            HBox topBar = new HBox(homeBtn);
            topBar.getStyleClass().add("top-bar");
            
            BorderPane wrapper = new BorderPane();
            wrapper.setTop(topBar);
            wrapper.setCenter(view);
            
            Scene scene = new Scene(wrapper, 600, 550);
            scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
            primaryStage.setScene(scene);
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
