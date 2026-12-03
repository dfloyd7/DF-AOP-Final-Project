package whackamoleproject;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

class Assets {
    private final Image mole = load("mole.PNG");
    private final Image emptyHole = load("EmptyHole.PNG");
    private final Image bonk = load("Bonk.PNG");

    private Image load(String name) {
        return new Image(Assets.class.getResourceAsStream(name));
    }

    private ImageView view(Image image) {
        ImageView v = new ImageView(image);
        v.setFitWidth(Config.IMAGE_SIZE);
        v.setFitHeight(Config.IMAGE_SIZE);
        v.setPreserveRatio(true);
        return v;
    }

    ImageView moleView() { return view(mole); }
    ImageView holeView() { return view(emptyHole); }
    ImageView bonkView() { return view(bonk); }
}