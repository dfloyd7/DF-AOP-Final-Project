package whackamoleproject;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;

/** Only builds and updates the game screen. */
class GameView {

    interface HoleClickListener {
        void onClick(int row, int col);
    }

    private final Assets assets;
    private final BorderPane root = new BorderPane();
    private final Button[][] holes = new Button[Config.SIZE][Config.SIZE];
    private final Label scoreLabel = new Label();
    private final Label highScoreLabel = new Label();
    private final Label statusLabel = new Label();
    private final HBox endButtons;

    GameView(Assets assets, HoleClickListener onHole, Runnable onPlayAgain, Runnable onMenu) {
        this.assets = assets;

        scoreLabel.setStyle(Config.BADGE_STYLE);
        highScoreLabel.setStyle(Config.BADGE_STYLE);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox topBar = new HBox(scoreLabel, spacer, highScoreLabel);
        topBar.setAlignment(Pos.CENTER);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        for (int r = 0; r < Config.SIZE; r++) {
            for (int c = 0; c < Config.SIZE; c++) {
                Button hole = new Button();
                hole.setPrefSize(Config.BUTTON_SIZE, Config.BUTTON_SIZE);
                hole.setMinSize(Config.BUTTON_SIZE, Config.BUTTON_SIZE);
                hole.setMaxSize(Config.BUTTON_SIZE, Config.BUTTON_SIZE);
                hole.setFocusTraversable(false);
                final int row = r;
                final int col = c;
                hole.setOnAction(e -> onHole.onClick(row, col));
                holes[r][c] = hole;
                showEmpty(r, c);
                grid.add(hole, c, r);
            }
        }

        statusLabel.setStyle(Config.LABEL_STYLE);
        statusLabel.setWrapText(true);
        statusLabel.setTextAlignment(TextAlignment.CENTER);

        Button playAgain = new Button("Play Again");
        playAgain.setStyle(Config.BUTTON_STYLE);
        playAgain.setOnAction(e -> onPlayAgain.run());
        Button menu = new Button("Main Menu");
        menu.setStyle(Config.BUTTON_STYLE);
        menu.setOnAction(e -> onMenu.run());

        endButtons = new HBox(15, playAgain, menu);
        endButtons.setAlignment(Pos.CENTER);
        endButtons.setVisible(false);

        VBox bottom = new VBox(12, statusLabel, endButtons);
        bottom.setAlignment(Pos.CENTER);
        bottom.setMinHeight(110);

        root.setTop(topBar);
        root.setCenter(grid);
        root.setBottom(bottom);
        root.setPadding(new Insets(20));
        root.setStyle(Config.BACKGROUND);
    }

    BorderPane getRoot() { return root; }

    void setScore(int score) { scoreLabel.setText("Score: " + score); }
    void setBest(int best) { highScoreLabel.setText("Best: " + best); }
    void setStatus(String text) { statusLabel.setText(text); }
    void setEndButtonsVisible(boolean visible) { endButtons.setVisible(visible); }

    void showEmpty(int r, int c) {
        holes[r][c].setGraphic(assets.holeView());
        holes[r][c].setStyle(Config.HOLE_STYLE);
    }

    void showMole(int r, int c) {
        holes[r][c].setGraphic(assets.moleView());
        holes[r][c].setStyle(Config.HOLE_STYLE);
    }

    void showBonk(int r, int c) {
        holes[r][c].setGraphic(assets.bonkView());
    }
}