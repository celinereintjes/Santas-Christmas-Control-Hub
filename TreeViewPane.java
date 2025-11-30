package app.view;

import app.controller.TreeController;
import app.model.trees.InvalidHeightException;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * JavaFX pane for viewing and managing Christmas trees
 */
public class TreeViewPane extends VBox {
    private TreeController controller;
    private ListView<String> treeListView;
    private TextField heightField;
    private TextField typeField;
    private Button addTreeButton;
    private Button removeTreeButton;
    private Label countLabel;

    public TreeViewPane(TreeController controller) {
        this.controller = controller;
        initializeComponents();
        layoutComponents();
    }

    private void initializeComponents() {
        treeListView = new ListView<>();
        heightField = new TextField();
        heightField.setPromptText("Height (feet)");
        typeField = new TextField();
        typeField.setPromptText("Type (e.g., Pine, Fir)");
        
        addTreeButton = new Button("Add Tree");
        removeTreeButton = new Button("Remove Tree");
        countLabel = new Label("Total Trees: 0");

        addTreeButton.setOnAction(e -> handleAddTree());
        removeTreeButton.setOnAction(e -> handleRemoveTree());
    }

    private void layoutComponents() {
        this.setSpacing(10);
        
        HBox inputBox = new HBox(10);
        inputBox.getChildren().addAll(heightField, typeField, addTreeButton);

        this.getChildren().addAll(
            new Label("Christmas Trees"),
            treeListView,
            countLabel,
            inputBox,
            removeTreeButton
        );
    }

    private void handleAddTree() {
        try {
            double height = Double.parseDouble(heightField.getText());
            String type = typeField.getText();
            
            controller.createTree(height, type);
            updateDisplay();
            
            heightField.clear();
            typeField.clear();
        } catch (NumberFormatException e) {
            showError("Invalid height", "Please enter a valid number for height.");
        } catch (InvalidHeightException e) {
            showError("Invalid height", e.getMessage());
        }
    }

    private void handleRemoveTree() {
        // Implementation for removing a tree
        updateDisplay();
    }

    private void updateDisplay() {
        countLabel.setText("Total Trees: " + controller.getAllTrees().size());
        // Update tree list view
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
