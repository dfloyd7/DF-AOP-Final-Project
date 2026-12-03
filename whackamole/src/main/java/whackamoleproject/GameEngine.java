package whackamoleproject;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

/** Game rules for spawning, timers, scoring, and game over. */
class GameEngine {
    private static final int SIZE = Config.SIZE;

    private final HighScoreStore store;
    private final GameView view;
    private final boolean[][] moleActive = new boolean[SIZE][SIZE];
    private final ScheduledFuture<?>[][] expiryTasks = new ScheduledFuture<?>[SIZE][SIZE];
    private final Random random = new Random();

    private ScheduledExecutorService spawner;
    private int score = 0;
    private int highScore;
    private boolean running = false;
    private double spawnInterval = Config.START_INTERVAL;
    private int lastRow = -1;
    private int lastCol = -1;

    GameEngine(Assets assets, HighScoreStore store, Runnable onMenu) {
        this.store = store;
        this.highScore = store.load();
        this.view = new GameView(assets, this::whack, this::startGame, onMenu);
    }

    Pane getRoot() { return view.getRoot(); }
    int getHighScore() { return highScore; }

    void startGame() {
        if (spawner != null) {
            spawner.shutdownNow();
        }
        spawner = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r);
            t.setDaemon(true);
            return t;
        });

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                moleActive[r][c] = false;
                view.showEmpty(r, c);
            }
        }

        score = 0;
        spawnInterval = Config.START_INTERVAL;
        lastRow = -1;
        lastCol = -1;
        running = true;

        view.setScore(score);
        view.setBest(highScore);
        view.setStatus("");
        view.setEndButtonsVisible(false);

        scheduleNextSpawn(500);
    }

    private void scheduleNextSpawn(long delayMs) {
        spawner.schedule(() -> Platform.runLater(this::spawnMole),
                delayMs, TimeUnit.MILLISECONDS);
    }

    private void spawnMole() {
        if (!running) return;

        List<int[]> free = new ArrayList<>();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (!moleActive[r][c]) free.add(new int[]{r, c});
            }
        }
        if (free.size() > 1) {
            free.removeIf(h -> h[0] == lastRow && h[1] == lastCol);
        }

        if (!free.isEmpty()) {
            int[] pick = free.get(random.nextInt(free.size()));
            final int r = pick[0];
            final int c = pick[1];

            moleActive[r][c] = true;
            view.showMole(r, c);
            lastRow = r;
            lastCol = c;

            long lifetime = Math.max(Config.MIN_LIFETIME, (long) (spawnInterval * 1.5));
            expiryTasks[r][c] = spawner.schedule(
                    () -> Platform.runLater(() -> missed(r, c)),
                    lifetime, TimeUnit.MILLISECONDS);
        }

        spawnInterval = Math.max(Config.MIN_INTERVAL, spawnInterval * Config.SPEEDUP);
        scheduleNextSpawn((long) spawnInterval);
    }

    void whack(int row, int col) {
        if (!running || !moleActive[row][col]) return;

        if (expiryTasks[row][col] != null) {
            expiryTasks[row][col].cancel(false);
        }

        moleActive[row][col] = false;
        view.showBonk(row, col);

        PauseTransition pause = new PauseTransition(Duration.millis(Config.BONK_MILLIS));
        pause.setOnFinished(e -> {
            if (!moleActive[row][col]) {
                view.showEmpty(row, col);
            }
        });
        pause.play();

        score++;
        view.setScore(score);
    }

    private void missed(int row, int col) {
        if (!running || !moleActive[row][col]) return;
        endGame();
    }

    private void endGame() {
        running = false;
        spawner.shutdownNow();

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                moleActive[r][c] = false;
                view.showEmpty(r, c);
            }
        }

        if (score > highScore) {
            highScore = score;
            store.save(highScore);
            view.setBest(highScore);
            view.setStatus("New high score: " + score + "!");
        } else {
            view.setStatus("Game over! Final score: " + score);
        }
        view.setEndButtonsVisible(true);
    }
}