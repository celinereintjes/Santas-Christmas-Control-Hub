package app.view;

import app.controller.GiftController;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

/**
 * JavaFX pane for displaying and managing gifts
 */
public class GiftViewPane extends VBox {
    private GiftController controller;
    private ListView<String> giftListView;
    private Label totalLabel;
    private Button addButton;
    private Button removeButton;

    public GiftViewPane(GiftController controller) {
        this.controller = controller;
        initializeComponents();
        layoutComponents();
    }

    private void initializeComponents() {
        giftListView = new ListView<>();
        totalLabel = new Label("Total Gifts: 0");
        addButton = new Button("Add Gift");
        removeButton = new Button("Remove Gift");

        addButton.setOnAction(e -> handleAddGift());
        removeButton.setOnAction(e -> handleRemoveGift());
    }

    private void layoutComponents() {
        this.setSpacing(10);
        this.getChildren().addAll(
            new Label("Gift Registry"),
            giftListView,
            totalLabel,
            addButton,
            removeButton
        );
    }

    private void handleAddGift() {
        // Implementation for adding a gift
        updateDisplay();
    }

    private void handleRemoveGift() {
        // Implementation for removing a gift
        updateDisplay();
    }

    private void updateDisplay() {
        totalLabel.setText("Total Gifts: " + controller.getTotalGiftCount());
        // Update gift list view
    }
}
