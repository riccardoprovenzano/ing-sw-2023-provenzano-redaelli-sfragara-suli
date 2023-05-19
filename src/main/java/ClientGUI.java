/*
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;


import java.io.InputStream;
import java.net.URL;


public class ClientGUI extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage primaryStage) throws Exception{
        System.out.println("Sono nello start");
        URL fxml = getClass().getResource("/Home.fxml");
        if(fxml!=null) {
            Parent root = FXMLLoader.load(fxml);
            primaryStage.setTitle("My Shelfie");
            primaryStage.setScene(new Scene(root));
            InputStream iconStream = ClientGUI.class.getResourceAsStream("/Elements/HomeScene/Icon 50x50px.png");
            if(iconStream != null)
                primaryStage.getIcons().add(new Image(iconStream));
            primaryStage.show();
        }
    }
}
*/