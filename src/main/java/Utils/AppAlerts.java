package Utils;

import javafx.scene.control.Alert;
import javafx.scene.control.Label;

public final class AppAlerts {
    private AppAlerts() {}

    public static Alert create(Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.getDialogPane().getStylesheets().add(
                AppAlerts.class.getResource("/Dashboardv/dialogs.css").toExternalForm());

        Label badge = new Label(switch (type) {
            case INFORMATION -> "✓";
            case CONFIRMATION -> "?";
            case ERROR -> "×";
            case WARNING -> "!";
            default -> "i";
        });
        badge.getStyleClass().add("dialog-badge");
        alert.setGraphic(badge);
        return alert;
    }
}
