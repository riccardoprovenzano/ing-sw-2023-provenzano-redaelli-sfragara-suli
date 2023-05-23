package softeng_gc10_My_Shelfie;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import java.io.InputStream;
import java.util.Objects;


public class ClientGUI extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage primaryStage) throws Exception{
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/Scenes/Home.fxml")));
            Scene scene = new Scene(root);
            primaryStage.setTitle("My Shelfie");
            primaryStage.setScene(scene);
            InputStream iconStream = ClientGUI.class.getResourceAsStream("/Elements/HomeScene/Icon 50x50px.png");
            if (iconStream != null)
                primaryStage.getIcons().add(new Image(iconStream));
            primaryStage.show();
    }
}
