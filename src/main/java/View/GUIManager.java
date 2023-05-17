package View;

import Model.ModelView.ShelfView;
import Model.Tile;
import Network.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.*;
import java.rmi.*;
import java.util.List;

//fx:controller="src/main/java/View/GUIManager"

public class GUIManager extends View {
    ClientController client;
    JFrame frame;
    private boolean isGameOver;

    //all function for components management

    public GUIManager(ClientController client, JFrame frame){
        this.client = client;
        isGameOver = false;
        this.frame = frame;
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
