package whackamoleproject;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private Scene scene;
    private MenuView menu;
    private GameEngine engine;

    @Override
    public void start(Stage stage) {
        Assets assets = new Assets();
        HighScoreStore store = new HighScoreStore();

        engine = new GameEngine(assets, store, this::showMenu);
        menu = new MenuView(engine.getHighScore(), this::startGame);

        scene = new Scene(menu.getRoot(), Config.WINDOW_WIDTH, Config.WINDOW_HEIGHT);
        stage.setTitle("Whack-a-Mole");
        stage.setScene(scene);
        stage.show();
    }

    private void startGame() {
        scene.setRoot(engine.getRoot());
        engine.startGame();
    }

    private void showMenu() {
        menu.setHighScore(engine.getHighScore());
        scene.setRoot(menu.getRoot());
    }

    public static void main(String[] args) {
        launch(args);
    }
}