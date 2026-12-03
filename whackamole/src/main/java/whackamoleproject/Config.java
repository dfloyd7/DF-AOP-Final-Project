package whackamoleproject;

final class Config {
    private Config() {}

    // Layout
    static final int SIZE = 3;
    static final double BUTTON_SIZE = 150;
    static final double IMAGE_SIZE = 140;
    static final double WINDOW_WIDTH = 560;   
    static final double WINDOW_HEIGHT = 760;

    // Difficulty
    static final double START_INTERVAL = 1200;
    static final double MIN_INTERVAL = 350;
    static final double SPEEDUP = 0.97;
    static final long MIN_LIFETIME = 700;
    static final long BONK_MILLIS = 200;

    // Styles
    static final String BACKGROUND = "-fx-background-color: #4CAF50;";
    static final String LABEL_STYLE =
            "-fx-font-size: 20px; -fx-text-fill: white; -fx-font-weight: bold;";
    static final String BADGE_STYLE =
            "-fx-font-size: 22px; -fx-text-fill: white; -fx-font-weight: bold;" +
            "-fx-background-color: rgba(0,0,0,0.25); -fx-background-radius: 20;" +
            "-fx-padding: 8 18 8 18;";
    static final String BUTTON_STYLE =
            "-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #2E7D32;" +
            "-fx-background-color: white; -fx-background-radius: 25;" +
            "-fx-padding: 10 28 10 28; -fx-cursor: hand;";
    static final String HOLE_STYLE =
            "-fx-background-color: transparent;" +
            "-fx-background-insets: 0;" +
            "-fx-padding: 0;" +
            "-fx-border-color: transparent;" +
            "-fx-focus-color: transparent;" +
            "-fx-faint-focus-color: transparent;";
}