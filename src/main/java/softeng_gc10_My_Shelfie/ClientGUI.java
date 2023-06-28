package softeng_gc10_My_Shelfie;

import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.ScrollPane;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;

import java.io.InputStream;
import java.util.Objects;

public class ClientGUI extends Application {
    /**
     * Method main that launches ClientGUI
     *
     * @param args of type String[]
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Loads primary stage with the first scene and launches the window
     * @param primaryStage primary stage to load
     **/
    @Override
    public void start(Stage primaryStage) throws Exception{
        primaryStage.setOnCloseRequest(e -> {
            // Handle the window close event
            System.exit(0);
        });
        primaryStage.setResizable(true);
        Screen screen = Screen.getPrimary();
        Rectangle2D screenBounds = screen.getBounds();

        double screenWidth = screenBounds.getWidth();
        double screenHeight = screenBounds.getHeight();
        screenHeight -= 10;
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/Scenes/HomeScene.fxml")));

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setContent(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        primaryStage.setTitle("My Shelfie");
        primaryStage.setScene(new Scene(scrollPane,screenWidth,screenHeight));
        InputStream iconStream = ClientGUI.class.getResourceAsStream("/Elements/HomeScene/Icon 50x50px.png");
        assert iconStream != null;
        primaryStage.getIcons().add(new Image(iconStream));
        primaryStage.show();
    }
}
