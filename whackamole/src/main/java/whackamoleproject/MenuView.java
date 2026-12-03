package whackamoleproject;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

class MenuView {
    private final VBox root;
    private final Label highScoreLabel;

    MenuView(int highScore, Runnable onStart) {
        Label title = new Label("Whack-a-Mole");
        title.setStyle(
                "-fx-font-size: 56px; -fx-text-fill: white; -fx-font-weight: bold;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 4);");

        Label subtitle = new Label("Don't let a mole escape!");
        subtitle.setStyle(
                "-fx-font-size: 20px; -fx-text-fill: white;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 4, 0, 0, 2);");

        highScoreLabel = new Label();
        highScoreLabel.setStyle(Config.BADGE_STYLE);
        setHighScore(highScore);

        Button startButton = new Button("Start Game");
        startButton.setStyle(Config.BUTTON_STYLE);
        startButton.setOnAction(e -> onStart.run());

        VBox titleBox = new VBox(6, title, subtitle);
        titleBox.setAlignment(Pos.CENTER);

        root = new VBox(45, titleBox, highScoreLabel, startButton);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.setStyle(Config.BACKGROUND);
    }

    VBox getRoot() { return root; }

    void setHighScore(int highScore) {
        highScoreLabel.setText("High Score: " + highScore);
    }
}