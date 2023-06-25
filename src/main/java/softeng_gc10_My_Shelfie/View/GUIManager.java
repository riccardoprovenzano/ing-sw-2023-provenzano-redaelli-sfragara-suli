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
import softeng_gc10_My_Shelfie.View.GUI.GameOverController;
import softeng_gc10_My_Shelfie.View.GUI.SceneController;

import java.io.IOException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.LinkedHashMap;
import java.util.List;

public class GUIManager extends View {
    //GENERAL
    SceneController sceneController;
    Scene currentScene;
    GameController gameController;
    GameOverController gameOverController;
    ClientController client;
    boolean isServerReady;
    boolean connected ;
    boolean startGame;
    boolean created;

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
        connected = false;
        startGame = false;
        created = false;
    }

    @FXML
    public void initialize() {
        connectionBox.getItems().addAll("RMI","SOCKET");
    }

    @Override
    public void showException(String s,String nickname){
        gameController.showException(s,nickname);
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
    public void joinGame() {
        //CONNECTION
        String connectionType;
        String ip;

        ip = ipAddressField.getText();
        if(ip.isEmpty()){
            errorLabel.setText("Insert ip address, please.");
            return;
        }

        connectionType = connectionBox.getValue();
        if(!created) {
            if(connectionType == null){
                errorLabel.setText("Please select an option");
                return;
            }
            if (connectionType.equals("RMI")){
                createRMIClient(ip);
                created = true;
            }

            else if (connectionType.equals("SOCKET")){
                createSocketClient(ip);
                created = true;
            }

            else {
                errorLabel.setText("Please select an option");
                return;
            }
            connectionBox.setVisible(false);
        }
        if(!connected) {
            try {
                connected = client.sendJoinRequest();
                if (!connected && isServerReady) {
                    errorLabel.setText("Waiting for creation of the game. Retry later...");
                    return;
                }
            } catch (NotBoundException e) {
                errorLabel.setText("Server not found");
                created = false;
                isServerReady = false;
                return;
            }
            catch(FullGameException e){
                errorLabel.setText("Come back for the next game");
                return;
            }
            ipAddressField.setVisible(false);
        }
        //NEXT SCENE
        this.currentScene = joinButton.getScene();

        //NICKNAME
        String nickname;

        nickname = nicknameField.getText();
         if (nickname.isEmpty()) {
            errorLabel.setText("Insert a nickname please.");
            return;
        }
        boolean flag = client.setNickname(nickname);

         if(!flag){
             errorLabel.setText("Nickname already used. Choose another one.");
             return;
         }


        if(!startGame){
            nextScene();
            if(!client.iAmFirst() )
                sceneController.changePane(gameController.getNumberPlayers(), gameController.getLoadingPane());
        }


    }

    //SETUP
    public void createScene(){
        startGame = true;
        if(gameController == null) {
            nextScene();
            sceneController.changePane(gameController.getNumberPlayers(), gameController.getLoadingPane());
        }
        gameController.updateBoard();
        gameController.createShelves(client.getShelf().size());
        gameController.addSharedGoals(client.getTokenInGame());
        gameController.addPersonalGoals(client.getPGoal());
        gameController.notifyTurn();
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
        gameController.showChat(chat);
    }
    @Override
    public void receiveNewMessage(){
        gameController.receiveNewMessage();
    }

    public void showSelectedTiles(Tile[] tiles){
        gameController.fillSelectedTilesPane(tiles);
    }

    //GO TO GAME SCENE
    public void nextScene(){
        try{
            gameController = (GameController) sceneController.switchScene(currentScene,"/Scenes/GameScene.fxml");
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

    }
    @Override
    public void showClassification(LinkedHashMap<String,Integer> classification) {
        gameController.endGame(classification);
    }
}