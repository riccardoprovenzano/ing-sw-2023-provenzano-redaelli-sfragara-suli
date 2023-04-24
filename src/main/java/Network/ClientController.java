package Network;

import Model.*;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;
import org.example.View.TextualUI;
import org.example.View.View;


import java.io.IOException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;

public class ClientController extends UnicastRemoteObject implements Client, Runnable {
    private Server server;
    private final View view;
    private String nickname;
    private ArrayList<Token> achievement;
    private BoardView board;
    private ClientState turnState;
    private String[] sharedGoals;
    private Personal pGoal;
    private int selectedTilesLength;
    private int points;
    public ClientController() throws RemoteException {
        turnState = ClientState.READY;
        this.points = 0;
        this.achievement = new ArrayList<>();
        this.view = new TextualUI(this);
    }

    @Override
    public String getNickname() throws RemoteException {
        return nickname;
    }

    public void setState(ClientState state){
        this.turnState = state;
    }

    public ClientState getState(){
        return this.turnState;
    }

    public void sendJoinRequest() throws RemoteException {
        Registry registry = LocateRegistry.getRegistry();
        try {
            this.server = (Server) registry.lookup("server");
            server.registerClient(this);
        } catch (NotBoundException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public void receivePoints(int points){
        view.showPoints(points);
    }
    public void removeTiles(BoardView boardView){
        view.removeTiles(boardView);
    }

    public void receiveSelectedTiles(Tile[] tiles){
        selectedTilesLength = tiles.length;
        view.showSelectedTiles(tiles);
    }

    public void receiveUpdatedShelf(ShelfView shelfView) throws RemoteException{
        view.showShelf(shelfView);
    }

    public boolean setNickname(String nickname) throws IOException {
        this.nickname = nickname;
        return server.setNickname(nickname);
    }

    public boolean isMyTurn() throws RemoteException {
        return server.getTurn(this).equals(nickname);
    }

    public boolean iAmFirst() throws RemoteException {
        return server.areYouFirst(this);
    }

    public void setupMatch(int numOfPlayers) throws RemoteException {
        server.setupMatch(this, numOfPlayers);
    }

    public void endTurn() throws RemoteException {
        server.endTurn(this);
    }

    public boolean selectedOrder(int column, int[] listOfIndex) throws Exception {
        if(selectedTilesLength == listOfIndex.length) {
            server.selectedOrder(column, listOfIndex, this);
            return true;
        }
        return false;
    }

    public void pickTiles(int x, int y, char direction, int num) throws RemoteException {
        server.pickTiles(x,y,direction,num,this);
    }

    public void setBoard(BoardView boardView){
        this.board = boardView;
    }

    @Override
    public void receiveCurrentTurn(GameView gameView) throws RemoteException {
        view.visualizeTurn(gameView);
    }

    public BoardView getBoard(){
        return board;
    }

    public void run() {
        new Thread(() -> {
            try {
                view.run();
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }
    public void showToken(){
        view.showAllTokens(achievement);
    }

    @Override
    public void addToken(Token newToken){
        achievement.add(newToken);
        showToken();
    }

    public void lostToken(Token newToken){
        view.lostToken(newToken);
    }

    @Override
    public void receivePersonalGoal(Personal pGoal) throws RemoteException {
        setPGoal(pGoal);
        view.showPersonalGoal();
    }

    public void setPGoal(Personal pGoal) {
        this.pGoal = pGoal;
    }

    public Personal getPGoal(){
        return this.pGoal;
    }

    public void receiveSharedGoals(String[] shareds)throws RemoteException{
        setSharedGoals(shareds);
        view.showSharedGoals();
    }

    public String[] getSharedGoals() {
        return sharedGoals;
    }

    public void setSharedGoals(String[] sharedGoals) {
        this.sharedGoals = sharedGoals;
    }

    public int getCurrentPoints(){
       return points;
    }
    public ArrayList<Token> getGoalsDone(){
        return achievement;
    }
}


