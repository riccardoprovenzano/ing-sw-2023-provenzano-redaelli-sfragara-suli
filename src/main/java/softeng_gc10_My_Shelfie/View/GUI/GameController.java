package softeng_gc10_My_Shelfie.View.GUI;

import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Network.ClientController;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

import java.util.*;

public class GameController {
    @FXML
            GridPane boardGrid;
    @FXML
            GridPane shelfZero;
    @FXML
            GridPane shelfOne;
    @FXML
            GridPane shelfTwo;
    @FXML
            GridPane shelfThree;
    @FXML
            ImageView firstShared;
    @FXML
            ImageView secondShared;
    ClientController client;
    public GameController(ClientController client){
        this.client = client;
        setupGame();
    }

    public void run(){}

    public void setupGame(){
        setupBoard();
        setupShelves();
        setupShared();
    }

    private void setupBoard() {
        Tile[][] board = client.getBoard().getMatrix();

        for(int i=0; i<9; i++){
            for (int j=0; j<9; j++){
                if(board[i][j].getImage()!=null) {
                    String imagePath = "/" + board[i][j].getImage();
                    System.out.println(imagePath);
                    Image image = new Image(imagePath);
                    ImageView imageView = new ImageView(image);
                    imageView.setFitHeight(50);
                    imageView.setFitWidth(50);
                    GridPane.setConstraints(imageView, j, i);
                    boardGrid.getChildren().add(imageView);
                }
            }
        }
    }

    public void setupShelves(){
        List<ShelfView> shelfViews = client.getShelf();
        int player=0;
        for(ShelfView shelfView: shelfViews) {
            switch (player){
                case 0->buildShelf(shelfView, shelfZero);
                case 1-> buildShelf(shelfView, shelfOne);
                case 2-> buildShelf(shelfView, shelfTwo);
                case 3-> buildShelf(shelfView, shelfThree);
            }
            player ++;
        }
    }

    private void buildShelf(ShelfView shelfView, GridPane buildGrid){
        Tile[][] shelf = shelfView.getGrill();
        for(int i=0;i<6;i++){
            for(int j=0;j<5;j++){
                if(shelf[i][j]!=null) {
                    String imagePath = "/" + shelf[i][j].getImage();
                    Image image = new Image(imagePath);
                    ImageView imageView = new ImageView(image);
                    imageView.setFitHeight(30);
                    imageView.setFitWidth(30);
                    GridPane.setConstraints(imageView, j, i);
                    buildGrid.getChildren().add(imageView);
                }
            }
        }

        if(client.getCurrentTurn().equals(shelfView.getNickname())){
            //COUCH ENABLE
            System.out.println();
        }
    }

    public void setupShared(){
        String[] shareds = client.getSharedGoals();
        String[] info;
        for(int i =0; i<2; i++){
            System.out.println(shareds[i]);
            info = shareds[i].split(":");
            System.out.println(info);
            String name = info[0];
            System.out.println(name);
            String path = "/Elements/common goal cards/"+ name + ".jpg";
            System.out.println(path);
            Image image = new Image(path);
            if(i==0)
                firstShared.setImage(image);
            else
                secondShared.setImage(image);
        }
    }
}
