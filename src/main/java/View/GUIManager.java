/*
package View;

import Model.ModelView.ShelfView;
import Model.Tile;
import Network.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.Pane;

import javax.swing.*;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.List;

//fx:controller="src/main/java/View/GUIManager"

public class GUIManager extends View {
    @FXML
            Button joinButton;
    @FXML
            ComboBox<String> connectionBox;

    ClientController client;
    private boolean isGameOver;

    //all function for components management
    public GUIManager(){
        isGameOver = false;
    }
    @FXML
        public void initialize(){
            connectionBox.getItems().addAll("RMI","SOCKET");
            connectionBox.setValue("RMI");
            System.out.println("ComboBox inizializzata");
        }
    public void joinGame(ActionEvent actionEvent){
        System.out.println("joinGame");
        String connectionType = connectionBox.getValue();
        System.out.println("SELEZIONE " + connectionType);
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
                System.err.println("Something went wrong.");
            }
        }while(!connected);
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
*/