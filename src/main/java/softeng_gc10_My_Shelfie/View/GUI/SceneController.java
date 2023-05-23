package softeng_gc10_My_Shelfie.View.GUI;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.Scene;

import java.io.IOException;

public class SceneController {

    public SceneController(){
    }
    
    public GameController switchScene(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Scenes/GameScene.fxml"));
        Parent root = loader.load();

        GameController gameController = loader.getController();

        Scene scene = new Scene(root);

        scene.setRoot(root);

        return gameController;
    }
}
