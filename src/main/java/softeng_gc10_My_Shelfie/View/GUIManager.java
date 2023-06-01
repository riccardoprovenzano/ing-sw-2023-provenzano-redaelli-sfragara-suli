package softeng_gc10_My_Shelfie.View;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;

import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;
import softeng_gc10_My_Shelfie.Network.ClientController;
import softeng_gc10_My_Shelfie.Network.ClientControllerRMI;
import softeng_gc10_My_Shelfie.Network.ClientControllerSocket;
import softeng_gc10_My_Shelfie.Network.FullGameException;
import softeng_gc10_My_Shelfie.View.GUI.GameController;
import softeng_gc10_My_Shelfie.View.GUI.SceneController;

import java.io.IOException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.List;
import java.util.Scanner;

public class GUIManager extends View {
    //GENERAL
    SceneController sceneController;
    Scene currentScene;
    GameController gameController;
    ClientController client;
    boolean isServerReady;

    //HOME SCENE
    //NICKNAME and CONNECTION PANE
    @FXML   ComboBox<String> connectionBox;
    @FXML   Button joinButton;
    @FXML   TextField nicknameField;
    @FXML   TextField ipAddressField;
    @FXML   Pane initialPane;
    @FXML   Label errorLabel;

    public GUIManager(){
        //GENERAL
        sceneController = new SceneController();
        //FXML
        this.connectionBox = new ComboBox<>();
        isServerReady = false;
    }

    @FXML
    public void initialize() {
        connectionBox.getItems().addAll("RMI","SOCKET");
    }

    public void run(){
        isServerReady = true;
    }

    //CONNECTION Methods
    public void createRMIClient(String ip) {
        try{
                client = new ClientControllerRMI(ViewType.GUI,this, ip);
            }catch(RemoteException e){
                System.err.println("Try again.");
            }
    }
    public void createSocketClient(String ip) {
        client = new ClientControllerSocket(ip,5000, ViewType.GUI, this);
    }

    //SET NICKNAME
    public void joinGame(){
        //CONNECTION
        String connectionType;
        String ip;
        
        do{
            ip = ipAddressField.getText();
            }while(ip.isEmpty());

        do{
            connectionType = connectionBox.getValue();
            if(connectionType.equals("RMI"))
                createRMIClient(ip);
            else if(connectionType.equals("SOCKET"))
                createSocketClient(ip);
            else
                errorLabel.setText("Please select an option");
        }while(connectionType.isEmpty());

        boolean connected = false;
        do{
            try {
                connected = client.sendJoinRequest();
                if (!connected && isServerReady)
                    errorLabel.setText("Waiting for creation of the game. Retry later...");
            } catch (NotBoundException | FullGameException e) {
                errorLabel.setText("Connection failed. Try again.");
            }
        }while(!connected);

        //NEXT SCENE
        this.currentScene = joinButton.getScene();
        nextScene();

        //NICKNAME
        String nickname;
        do {
            nickname = nicknameField.getText();
             if (nickname.isEmpty()) {
                errorLabel.setText("GUIManager -> Insert a nickname please.");
            }
        }while(nickname.isEmpty());

        client.setNickname(nickname);

        if(!client.iAmFirst())
            sceneController.changePane(gameController.getNumberPlayers(),gameController.getLoadingPane());
    }

    //SETUP
    public void createScene(){
        gameController.updateBoard();
        gameController.createShelves(client.getShelf().size());
        gameController.addSharedGoals(client.getTokenInGame());
        gameController.addPersonalGoals(client.getPGoal());
    }

    public void updateBoard(){
        gameController.reDoBoard();
    }
    public void notifyTurn(){
        gameController.notifyTurn();
    }
    public void updateShelf(List<ShelfView> shelfViews){
        gameController.fillShelf();
    }

    public void updateTokenShared(Token t, String nickname){
        gameController.updateToken(t, nickname);
    }

    @Override
    public void showChat(String chat) {

    }

    public void showSelectedTiles(Tile[] tiles){
        gameController.fillSelectedTilesPane(tiles);
    }

    //GO TO GAME SCENE
    public void nextScene(){
        try{
            gameController = sceneController.switchScene(currentScene);
            gameController.setClient(client);
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    //FUNCTION FOR THE BACK
    @Override
    public void lostToken(Token newToken, String player) {

    }

    //FUNCTION FOR THE FRONT
    @Override
    public void showPoints(int points) {
        //Code for doing it.
        //It will be called from GameController.
    }
}