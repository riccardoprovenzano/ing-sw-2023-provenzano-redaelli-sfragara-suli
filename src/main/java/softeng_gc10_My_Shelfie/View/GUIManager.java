package softeng_gc10_My_Shelfie.View;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.Tile;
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

import java.awt.event.ActionEvent;
import java.io.IOException;
import java.net.URL;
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
    @FXML   Label errorLabel;

    //NUM OF PLAYERS PANE
    @FXML   Button submitButton;
    @FXML   Pane numberPlayers;
    @FXML   ComboBox<Integer> numOfPlayers;

    //LOADING PANE
    @FXML   Pane loadingPane;
    Scene currentScene;
    ClientController client;
    //private boolean isGameOver;

    //all function for components management
    public GUIManager(){
        //isGameOver = false;
        sceneController = new SceneController();
        this.connectionBox = new ComboBox<>();
        this.numOfPlayers = new ComboBox<>();
    }

    //public void setIsGameOver(){isGameOver = true;}

    @FXML
        public void initialize() {
        connectionBox.getItems().addAll("RMI","SOCKET");
        numOfPlayers.getItems().addAll(2,3,4);
    }

    //CONNECTION Methods
    public void createRMIClient() {
        try{
                client = new ClientControllerRMI(ViewType.GUI);
            }catch(RemoteException e){
                System.err.println("Try again.");
            }
    }
    public void createSocketClient() {
        client = new ClientControllerSocket("localhost",5000);
    }

    //SET NICKNAME
    public void joinGame(javafx.event.ActionEvent actionEvent){
        //CONNECTION
        String connectionType;
        do{
            connectionType = connectionBox.getValue();
            if(connectionType.equals("RMI"))
                createRMIClient();
            else if(connectionType.equals("SOCKET"))
                createSocketClient();
            else
                errorLabel.setText("Please select an option");
        }while(connectionType.isEmpty());
        System.out.println("GUIManager -> joinGame: 89");

        boolean connected = false;
        do{
            try {
                connected = client.sendJoinRequest();
            } catch (NotBoundException | FullGameException e) {
                errorLabel.setText("Connection failed. Try again.");
            }
        }while(!connected);
        System.out.println("GUIManager -> joinGame: 99");

        //NICKNAME
        String nickname;
        do {
            nickname = nicknameField.getText();
            if (nickname.isEmpty()) {
                errorLabel.setText("GUIManager -> Insert a nickname please.");
            }
        }while(nickname.isEmpty());

        System.out.println("GUIManager -> joinGame: 109");
        boolean outcome = client.setNickname(nickname);
        System.out.println("GUIManager -> joinGame: 112");

        //NEXT PANE
        if(client.iAmFirst() && outcome){
            sceneController.changePane(initialPane,numberPlayers);
        }else if(outcome){
            sceneController.changePane(initialPane,loadingPane);
            this.currentScene = joinButton.getScene();
            System.out.println("GUIManager -> joinGame: 120");
            nextScene();
        }else{
            errorLabel.setText("Something went wrong. Try again.");
        }
    }

    public void setupMatch(){
        //NEXT PANE
        sceneController.changePane(numberPlayers,loadingPane);
        this.currentScene = joinButton.getScene();
        System.out.println("GUIManager -> " + currentScene.toString() + ": 125");

        //NUMBER OF PLAYERS
        Integer numPlayers;
        do{
            numPlayers = numOfPlayers.getValue();
            System.out.println("GUIManager -> setupMatch: 137");
            if(numPlayers != null)
                client.setupMatch(numPlayers);
            else
                errorLabel.setText("Please select an option");
            System.out.println("GUIManager -> setupMatch: 142");
        }while(numPlayers == null);

        nextScene();
    }
    public void nextScene(){
        //System.out.println("GUIManager -> nextScene: 144");
        //boolean flag = false;
        //while(!flag){
        //    flag = client.getGameReady();
        //}
        System.out.println("GUIManager -> nextScene: 149");
        try{
            gameController = sceneController.switchScene(currentScene);
            System.out.println("GUIManager -> nextScene: 152");
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    @Override
    public void updateScene(){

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