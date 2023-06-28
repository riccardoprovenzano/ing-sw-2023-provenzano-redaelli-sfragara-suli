package softeng_gc10_My_Shelfie.View.GUI;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.Scene;
import javafx.scene.layout.RowConstraints;

import java.io.IOException;

public class SceneController {

    /**
     * Constructor SceneController creates a new SceneController instance.
     */
    public SceneController(){
    }
    /**
     * Manages the scene's switch
     * @param scene new scene to show
     * @param newScene new scene's path
     * @return scene's controller
     */
    public Object switchScene(Scene scene,String newScene) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(newScene));
        Parent root = loader.load();
        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setContent(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scene.setRoot(scrollPane);
        return loader.getController();
    }

    /**
     * Manages the pane's exchange
     * @param previous the previous pane
     * @param next the next pane
     */
    public void changePane(Pane previous, Pane next){
        previous.setDisable(true);
        previous.setVisible(false);

        next.setDisable(false);
        next.setVisible(true);
    }
    /**
     * Manages the label's exchange
     * @param previous the previous label
     * @param next the next label
     */
    public void changeLabel(Label previous, Label next){
        previous.setDisable(true);
        previous.setVisible(false);

        next.setDisable(false);
        next.setVisible(true);
    }
    /**
     * Creates gridPane for shelf
     * @param x row to position gridPane
     * @param y column to position gridPane
     * @param dim dimension of gridPane
     * @param nickname player's nickname for gridPane id
     * @return gridPane created
     */
    public GridPane createGridPane(int y, int x, int dim, String nickname) {
        GridPane shelfGrid = new GridPane();
        shelfGrid.setLayoutX(x);
        shelfGrid.setLayoutY(y);
        shelfGrid.setPrefWidth(dim);
        shelfGrid.setPrefHeight(dim);
        shelfGrid.setId(nickname);

        for (int col = 0; col < 5; col++) {
            ColumnConstraints columnConstraints = new ColumnConstraints();
            columnConstraints.setPercentWidth((double) 100 / 5);
            shelfGrid.getColumnConstraints().add(columnConstraints);
        }
        for (int row = 0; row < 6; row++) {
            RowConstraints rowConstraints = new RowConstraints();
            rowConstraints.setPercentHeight((double) 100 / 6);
            shelfGrid.getRowConstraints().add(rowConstraints);
        }

        return shelfGrid;
    }
    /**
     * Adds overlay scene disabling the back pane
     * @param front the front pane
     * @param back the back pane
     */
    public void addOverlayScene(Pane back,Pane front){
        back.setDisable(true);

        front.setDisable(false);
        front.setVisible(true);
    }
    /**
     * Removes overlay scene enabling the exBack pane
     * @param exBack the exBack pane
     * @param exFront the exFront pane
     */
    public void removeOverlayScene(Pane exFront,Pane exBack){
        exBack.setDisable(false);

        exFront.setDisable(true);
        exFront.setVisible(false);
    }
}
