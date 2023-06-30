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
import java.util.LinkedHashMap;
import java.util.List;

public class GUIManager extends View {
    //GENERAL
    SceneController sceneController;
    Scene currentScene;
    GameController gameController;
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


    /**
     * Constructor GUI Manager creates a new GUI Manager instance.
     */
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

    /**
     * Initialize comboBox with default options
     */
    @FXML
    public void initialize() {
        connectionBox.getItems().addAll("RMI","SOCKET");
    }

    /**
     * Displays an exception within the game using the specified nickname.
     *
     * @param s the exception message to be displayed
     * @param nickname the nickname of the user to show the exception to
     */
    @Override
    public void showException(String s,String nickname){
        gameController.showException(s,nickname);
    }

    /**
     * Sets isServerReady true
     */
    public void run(){
        isServerReady = true;
    }

    /**
     * Creates new client with RMI connection
     * @param ip the server's ip address
     */
    //CONNECTION Methods
    private void createRMIClient(String ip) {
        try{
                client = new ClientControllerRMI(ViewType.GUI,this, ip);
            }catch(RemoteException e){
                System.err.println("Try again.");
            }
    }
    /**
     * Creates new client with Socket connection
     * @param ip the server's ip address
     */
    private void createSocketClient(String ip) {
        client = new ClientControllerSocket(ip,5000, ViewType.GUI, this);
    }

    //SET NICKNAME
    /**
     * Handles the game's setup, reading all the necessary(nickname, connection type, ip address) input from initial scene
     * Manages input exceptions
     */
    public void joinGame() {
        //CONNECTION
        String connectionType;
        String ip;

        ip = ipAddressField.getText();
        if(ip.isEmpty()){
            errorLabel.setText("Insert ip address, please.");
            errorLabel.setVisible(true);
            return;
        }
        connectionType = connectionBox.getValue();

        if(!created) {
            if(connectionType == null){
                errorLabel.setText("Please select an option");
                errorLabel.setVisible(true);
                return;
            } else if (connectionType.equals("RMI")){
                createRMIClient(ip);
                created = true;
            } else if (connectionType.equals("SOCKET")){
                createSocketClient(ip);
                created = true;
            } else {
                errorLabel.setText("Please select an option");
                errorLabel.setVisible(true);
                return;
            }
            connectionBox.setVisible(false);
        }

        if(!connected) {
            try {
                connected = client.sendJoinRequest();
                if(!connected && isServerReady) {
                    errorLabel.setText("Waiting for creation of the game. Retry later...");
                    errorLabel.setVisible(true);
                    return;
                }
            } catch (NotBoundException e) {
                errorLabel.setText("Server not found.");
                errorLabel.setVisible(true);
                created = false;
                isServerReady = false;
                return;
            } catch(FullGameException e) {
                connectionBox.setVisible(true);
                created = false;
                errorLabel.setText("Come back for the next game.");
                errorLabel.setVisible(true);
                return;
            }
        }

        ipAddressField.setVisible(false);

        //NEXT SCENE
        this.currentScene = joinButton.getScene();

        //NICKNAME
        String nickname;

        nickname = nicknameField.getText();
         if (nickname.isEmpty()) {
            errorLabel.setText("Insert a nickname please.");
            errorLabel.setVisible(true);
            return;
        }
        boolean flag = client.setNickname(nickname);

        if(!flag){
            errorLabel.setText("Nickname already used. Choose another one.");
            errorLabel.setVisible(true);
            return;
         }
        if(!startGame){
            nextScene();
            if(!client.iAmFirst())
                sceneController.changePane(gameController.getNumberPlayers(), gameController.getLoadingPane());
        }
    }

    //SETUP
    /**
     * Sets startGame to true and calls all the necessary methods that build the game scene, called
     * at the beginning of the game
     */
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
    /**
     *  Called by ClientReceiver when board changes its status
     */
    public void updateBoard(){
        gameController.reDoBoard();
    }

    /**
     * Notifies the advance in turn
     */
    public void notifyTurn(){
        gameController.notifyTurn();
    }
    /**
     *  Called by ClientReceiver when shelf changes its status
     * @param shelfViews all players' shelves to show
     */
    public void updateShelf(List<ShelfView> shelfViews){
        gameController.fillShelf();
    }
    /**
     *  Called by ClientReceiver when someone achieves a new token
     * @param t token achieved by player
     * @param nickname player's nickname obtained a new token
     */
    public void updateTokenShared(Token t, String nickname){
        gameController.updateToken(t, nickname);
    }

    /**
     * Displays chat
     * @param chat the chat to be shown
     */
    @Override
    public void showChat(String chat) {
        gameController.showChat(chat);
    }

    /**
     * Notifies new Message sent to client
     */
    @Override
    public void receiveNewMessage(){
        gameController.receiveNewMessage();
    }
    /**
     *  Called by ClientReceiver once the tiles were popped from the board
     * @param tiles tiles selected by player from the board
     */
    public void showSelectedTiles(Tile[] tiles){
        gameController.fillSelectedTilesPane(tiles);
    }

    //GO TO GAME SCENE

    /**
     * Changes the scene and gets its controller
     */
    private void nextScene(){
        try{
            gameController = (GameController) sceneController.switchScene(currentScene,"/Scenes/GameScene.fxml");
            gameController.setClient(client);
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    //FUNCTION FOR THE FRONT
    /**
     *Notifies all clients that a player made a new token
     * @param newToken token achieved
     * @param player player that made the new token
     */
    @Override
    public void lostToken(Token newToken, String player) {
        gameController.showAlert(player + " made this common goal: " + newToken.getTokenType(),Alert.AlertType.INFORMATION);
    }

    /**
     * Shows the leaderboard at the ending of the game
     * @param classification contains leaderboard with nicknames and points made
     */
    @Override
    public void showClassification(LinkedHashMap<String,Integer> classification) {
        gameController.endGame(classification);
    }
}