package app.controller;

import app.model.gifts.*;
import app.model.children.Child;
import javafx.animation.PauseTransition;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.util.Duration;

/**
 * Controller for managing gifts and gift assignments
 */
public class GiftController {
    private final TextField childNameField = new TextField();
    private final TextField giftDescriptionField = new TextField();
    private final ListView<String> outputList = new ListView<>();

    private final Registry<Gift> registry = new Registry<>();

    public Pane getView() {
        childNameField.setPromptText("Enter child's name...");
        giftDescriptionField.setPromptText("Describe the gift...");

        Button addGiftButton = new Button("🎁 Add Gift");
        addGiftButton.setOnAction(e -> addGift());

        VBox layout = new VBox(15,
                new Label("🎁 Gift Registry"),
                new HBox(10, childNameField, giftDescriptionField, addGiftButton),
                outputList
        );

        layout.setStyle("-fx-padding:20;");

        return layout;
    }

    private void addGift() {
        String name = childNameField.getText().trim();
        String gift = giftDescriptionField.getText().trim();

        if (name.isEmpty() || gift.isEmpty()) {
            showToast("Please fill in all fields!");
            return;
        }

        Child c = new Child(name, 10);
        Gift g = new Candy(gift, 10.0, "Sweet", 5);

        registry.addGift(c, g);

        showToast("Gift added!");
        outputList.getItems().add("🎁 " + c.getName() + " gets: " + gift);

        childNameField.clear();
        giftDescriptionField.clear();
    }

    private void showToast(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg);
        alert.setHeaderText(null);
        alert.show();

        PauseTransition delay = new PauseTransition(Duration.seconds(1.5));
        delay.setOnFinished(e -> alert.close());
        delay.play();
    }

    public int getTotalGiftCount() {
        return registry.getTotalGifts();
    }
}
