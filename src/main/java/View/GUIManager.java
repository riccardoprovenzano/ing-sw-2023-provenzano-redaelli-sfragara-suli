package View;

import Model.ModelView.ShelfView;
import Model.Tile;
import Network.*;
import View.GUI.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import org.w3c.dom.Text;

import java.io.IOException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.List;
import java.util.Objects;

public class GUIManager extends View {
    SceneController sceneController;
    GameController gameController;

    @FXML
            Button joinButton;
    @FXML
            Button setupMatchButton;
    @FXML
            ComboBox<String> connectionBox;
    @FXML
            TextField nicknameField;
    @FXML
            Pane numberPlayers;
    @FXML
            Pane loadingPane;
    @FXML
            Pane rootPane;
    @FXML
            ComboBox<Integer> numOfPlayers;
    Stage stage;



    ClientController client;
    private boolean isGameOver;

    //all function for components management
    public GUIManager(){
        isGameOver = false;
        sceneController = new SceneController();
    }

    @FXML
        public void initialize() {
        connectionBox.getItems().addAll("RMI", "SOCKET");
        connectionBox.setValue("RMI");
        numOfPlayers.getItems().addAll(2,3,4);
    }
    public void joinGame(ActionEvent actionEvent) throws IOException {
        String connectionType = connectionBox.getValue();
        String nickname = nicknameField.getText();
        System.out.println(connectionType);
        stage = (Stage) joinButton.getScene().getWindow();
        //conessione
        if(connectionType.equals("SOCKET"))
            client = new ClientControllerSocket("localhost",5000);
        else{
            try {
                client = new ClientControllerRMI(ViewType.GUI);
            }catch (RemoteException e){
                e.printStackTrace();
            }
        }

        boolean connected = false;
        do{
            try {
                connected = client.sendJoinRequest();
            } catch (NotBoundException | FullGameException e) {
                //da sostituire con label
                System.err.println("Something went wrong.");
            }
        }while(!connected);

        if(nickname.isEmpty()){
            //label error
        }
        boolean outcome = client.setNickname(nickname);
        rootPane.setVisible(false);
        rootPane.setDisable(true);
        System.out.println(client.iAmFirst() + " " + outcome);
        if(client.iAmFirst() && outcome){
            numberPlayers.setVisible(true);
            numberPlayers.setDisable(false);
        }else if(outcome){
            loadingPane.setVisible(true);
            loadingPane.setDisable(false);
        }else{
            //label ri-inserisci nickname
        }




            //sceneController.switchScene(actionEvent);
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
            gameController = new GameController(client);
            sceneController.switchScene(stage);
            }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void run(){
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