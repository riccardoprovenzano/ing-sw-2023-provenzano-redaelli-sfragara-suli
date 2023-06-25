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

    public SceneController(){
    }
    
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

    public void changePane(Pane previous, Pane next){
        previous.setDisable(true);
        previous.setVisible(false);

        next.setDisable(false);
        next.setVisible(true);
    }

    public void changeLabel(Label previous, Label next){
        previous.setDisable(true);
        previous.setVisible(false);

        next.setDisable(false);
        next.setVisible(true);
    }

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

    public void addOverlayScene(Pane back,Pane front){
        back.setDisable(true);

        front.setDisable(false);
        front.setVisible(true);
    }

    public void removeOverlayScene(Pane exFront,Pane exBack){
        exBack.setDisable(false);

        exFront.setDisable(true);
        exFront.setVisible(false);
    }
}
