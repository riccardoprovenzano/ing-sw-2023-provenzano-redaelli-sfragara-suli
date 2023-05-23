package softeng_gc10_My_Shelfie.View;

import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.Tile;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import softeng_gc10_My_Shelfie.Network.ClientController;
import softeng_gc10_My_Shelfie.Network.ClientControllerRMI;
import softeng_gc10_My_Shelfie.Network.ClientControllerSocket;
import softeng_gc10_My_Shelfie.Network.FullGameException;
import softeng_gc10_My_Shelfie.View.GUI.GameController;
import softeng_gc10_My_Shelfie.View.GUI.SceneController;

import java.io.IOException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.*;

public class GUIManager extends View {
    SceneController sceneController;
    GameController gameController;

    //NICKNAME and CONNECTION PANE
    @FXML   ComboBox<String> connectionBox;
    @FXML   Button joinButton;
    @FXML   TextField nicknameField;
    @FXML   Pane initialPane;


    //NUM OF PLAYERS PANE
    @FXML   Button setupMatchButton;
    @FXML   Pane numberPlayers;
    @FXML   Pane loadingPane;
    @FXML   ComboBox<Integer> numOfPlayers;
    Stage stage;
    ClientController client;
    private boolean isGameOver;

    //all function for components management
    public GUIManager(){
        isGameOver = false;
        sceneController = new SceneController();
    }

    public void setIsGameOver(){
        isGameOver = true;
    }

    @FXML
        public void initialize() {
        connectionBox.getItems().addAll("RMI","SOCKET");
        //numOfPlayers.getItems().addAll(2,3,4);
    }

    //CONNECTION Methods
    public void createRMIClient(ActionEvent actionEvent) {
        try{
                System.out.println("mmh");
                client = new ClientControllerRMI(ViewType.GUI);
            }catch(RemoteException e){
                System.err.println("Try again.");
            }
    }
    public void createSocketClient(ActionEvent actionEvent) {
        client = new ClientControllerSocket("localhost",5000);
    }

    //SET NICKNAME
    //stage = (Stage) joinButton.getScene().getWindow();
    public void joinGame(ActionEvent actionEvent){
        String nickname = nicknameField.getText();
        boolean connected = false;
        do{
            try {
                connected = client.sendJoinRequest();
            } catch (NotBoundException | FullGameException e) {
                System.err.println("Something went wrong.");
            }
        }while(!connected);

        if(nickname.isEmpty()){
            //label error
        }

        boolean outcome = client.setNickname(nickname);

        initialPane.setVisible(false);
        initialPane.setDisable(true);

        if(client.iAmFirst() && outcome){
            numberPlayers.setVisible(true);
            numberPlayers.setDisable(false);
        }else if(outcome){
            loadingPane.setVisible(true);
            loadingPane.setDisable(false);
        }else{
            System.err.println("Try Again");
        }
    }

    public void setupMatch(){
        Integer numPlayers = numOfPlayers.getValue();
        numberPlayers.setVisible(false);
        numberPlayers.setDisable(true);
        loadingPane.setVisible(true);
        loadingPane.setDisable(false);
        client.setupMatch(numPlayers);
    }

    @Override
    public void updateScene(){
        try{
            gameController = sceneController.switchScene(stage);
            }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void run(){
        gameController.run();
    }

    @Override
    public void showSelectedTiles(Tile[] tiles) {

    }

    @Override
    public void updateShelf(List<ShelfView> shelfView) {

    }

    @Override
    public void showPoints(int points) {

    }

}