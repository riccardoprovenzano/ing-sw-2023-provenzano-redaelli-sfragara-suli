package softeng_gc10_My_Shelfie.View.GUI;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.Scene;

import java.io.IOException;

public class SceneController {

    public SceneController(){
    }
    
    public GameController switchScene(Scene scene) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Scenes/GameScene.fxml"));
        System.out.println("pre-load");
        Parent root = loader.load();
        System.out.println("post-load");
        GameController gameController = loader.getController();
        scene.setRoot(root);
        return gameController;
    }

    public void changePane(Pane previous, Pane next){
        previous.setDisable(true);
        previous.setVisible(false);

        next.setDisable(false);
        next.setVisible(true);
    }
}
