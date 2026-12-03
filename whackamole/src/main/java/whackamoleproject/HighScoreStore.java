package whackamoleproject;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

class HighScoreStore {
    private static final Path FILE = Paths.get("highscore.txt");

    int load() {
        try {
            return Integer.parseInt(Files.readString(FILE).trim());
        } catch (Exception e) {
            return 0; // no file yet, or unreadable
        }
    }

    void save(int score) {
        try {
            Files.writeString(FILE, String.valueOf(score));
        } catch (Exception e) {
            System.out.println("Could not save high score: " + e.getMessage());
        }
    }
}