package Network;

import Model.*;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;
import View.TextualUI;
import View.View;


import java.io.IOException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ClientControllerRMI extends UnicastRemoteObject implements Client, Runnable, ClientController {
    private Server serverRMI;
    private boolean iAmFirst;
    private final View view;
    private String nickname;
    private String currentTurn;
    private final ArrayList<Token> achievement;
    private BoardView board;
    private HashMap<String[], Token> tokenInGame;
    private ClientState turnState;
    private String[] sharedGoals;
    private Personal pGoal;
    private int selectedTilesLength;
    private int points;
    private int personalPoints;
    private final List<ShelfView> shelfViews;
    private RemoteViewForClient rvc;

    public ClientControllerRMI() throws RemoteException {
        super();
        turnState = ClientState.READY;
        iAmFirst = false;
        this.points = 0;
        this.achievement = new ArrayList<>();
        this.view = new TextualUI(this);
        rvc = null;
        this.shelfViews = new ArrayList<>();
        run();
    }

    @Override
    public String getNickname() {
        return nickname;
    }

    public void setState(ClientState state){
        this.turnState = state;
    }

    public ClientState getState(){
        return this.turnState;
    }

    public boolean sendJoinRequest() throws NotBoundException, FullGameException{
        Registry registry;
        try {
            registry = LocateRegistry.getRegistry("localhost",1100);
            this.serverRMI = (Server) registry.lookup("server");
            if(serverRMI.isGameCreated() || !serverRMI.isLocked()){
                if(!serverRMI.registerClient(this))
                    throw new FullGameException("The number of players is full");
                return true;
            }
            return false;
        } catch (RemoteException e) {
            e.printStackTrace();
            System.err.println("Error remote.");
        }
        return false;
    }
    @Override
    public void receivePoints(int points){
        this.points = points;
        view.showPoints(points);
    }
    public void receiveFinalPoints(int p,PointsType type){
        this.points += p;
        view.showFinalPoints(p, type, points);
    }
    public void receiveBoard(BoardView boardView){
        this.board = boardView;
        view.printScreen();
        //view.showReceivedBoard(boardView);
    }

    public void receiveSelectedTiles(Tile[] tiles){
        selectedTilesLength = tiles.length;
        view.showSelectedTiles(tiles);
    }

    public void receiveUpdatedShelf(ShelfView shelfView) {
        if(shelfView != null)
            for(ShelfView s : this.shelfViews){
                if(s.getNickname().equals(shelfView.getNickname()))
                    shelfViews.set(shelfViews.indexOf(s),shelfView);
            }
       view.printScreen();
       //view.showShelf(shelfViews);
    }


    public void receiveNewShelf(ShelfView shelfView, int np) throws IOException, InterruptedException {
        boolean flag = false;
        if(shelfView != null)
            for(ShelfView s : this.shelfViews){
                if (s.getNickname().equals(shelfView.getNickname())) {
                    flag = true;
                    break;
                }
            }
        if(!flag) {
            assert shelfView != null;
            if (shelfView.getNickname().equals(nickname))
                shelfViews.add(0, shelfView);
            else
                shelfViews.add(shelfView);
        }
        if(shelfViews.size() == np)
            view.showShelf(shelfViews);
    }

    public boolean setNickname(String nickname){
        this.nickname = nickname;
        try {
            this.rvc = serverRMI.setNickname(nickname, this);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return rvc != null;
    }

    public void setLocalNickname(String nickname){

    }

    public boolean isNotMyTurn() {
        try {
            return !rvc.getTurn().equals(nickname);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return true;
    }

    public boolean iAmFirst() {
        try {
            return rvc.areYouFirst();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void setupMatch(int numOfPlayers) {
        try {
            serverRMI.setupMatch(this, numOfPlayers);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void endTurn() {
        try {
            rvc.endTurn();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public boolean selectedOrder(int column, int[] listOfIndex) {
        if(selectedTilesLength == listOfIndex.length) {
            try {
                rvc.selectedOrder(column, listOfIndex);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            return true;
        }
        return false;
    }

    public void pickTiles(int x, int y, char direction, int num) {
        try {
            rvc.pickTiles(x,y,direction,num);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void receiveCurrentTurn(GameView gameView) {
        this.currentTurn = gameView.getPlayerInTurn();
        view.visualizeTurn(gameView);
    }

    public String getCurrentTurn() {
        return currentTurn;
    }

    public BoardView getBoard(){
        return board;
    }

    public void run() {
        view.clearScreen();
        view.run();
    }

    @Override
    public void addToken(Token newToken){
        achievement.add(newToken);
        //showToken();
        view.showAllTokens(newToken);
    }

    public void lostToken(Token newToken, String player){
        view.lostToken(newToken, player);
    }

    @Override
    public void receivePersonalGoal(Personal pGoal){
        setPGoal(pGoal);
        view.showPersonalGoal();
    }

    public void setPGoal(Personal pGoal) {
        this.pGoal = pGoal;
    }
    public void receivePersonalPoints(int personalPoints) {
        setPersonalPoints(personalPoints);
    }

    public Personal getPGoal(){
        return this.pGoal;
    }

    public void receiveSharedGoals(String[] shareds) {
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

    public List<ShelfView> getShelf() {
        return this.shelfViews;
    }

    public void theWinnerIs(String winner){
        view.theWinnerIs(winner);
    }
    public void setPersonalPoints(int personalPoints) {
        this.personalPoints = personalPoints;
    }
    public int getPersonalPoints() {
        return personalPoints;
    }

    @Override
    public void updateToken(HashMap<String[], Token> token) {
        this.tokenInGame = token;
        if(board!=null){
            view.showReceivedBoard(board);
        }

    }
    public HashMap<String[],Token> getTokenInGame(){
        return tokenInGame;
    }

    @Override
    public void notifyNewMessage() {
        System.out.println("You received a new message");
    }

    public void sendChatMessage(String s) {
        try {
            rvc.receiveChatMessage(s);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }


    public void showChat() {
        try {
            rvc.showChat();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
    public void receiveException(String s, String nickname){
        view.showException(s,nickname);
    }

    @Override
    public void sendChat(String chat) {

    }

    @Override
    public void setFirstPlayer() {
        this.iAmFirst = true;
    }

    public void resetState(ClientState s){
        if(s.equals(ClientState.READY))
                setState(ClientState.POP);
        else
            setState(ClientState.READY);
    }
}


// show chat deve seguire il pattern mvc come tutti