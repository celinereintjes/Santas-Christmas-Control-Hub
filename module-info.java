module app {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;
    
    // Santa application exports
    exports app;
    exports app.model.gifts;
    exports app.model.children;
    exports app.model.lights;
    exports app.model.trees;
    exports app.controller;
    exports app.view;
    
    // Open packages for JavaFX reflection
    opens app to javafx.fxml;
    opens app.controller to javafx.fxml;
    opens app.view to javafx.fxml;
}
