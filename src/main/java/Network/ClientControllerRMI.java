package Network;

import Model.*;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;
import View.TextualUI;
import View.View;


import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;

public class ClientControllerRMI extends UnicastRemoteObject implements Client, Runnable, ClientController {
    private ServerRMI serverRMI;
    private final View view;
    private String nickname;
    private final ArrayList<Token> achievement;
    private BoardView board;
    private HashMap<String, Token> tokenInGame;
    private ClientState turnState;
    private String[] sharedGoals;
    private Personal pGoal;
    private int selectedTilesLength;
    private int points;
    private int personalPoints;
    private ShelfView shelfView;
    private RemoteViewForClient rvc;

    public ClientControllerRMI() throws RemoteException {
        super();
        turnState = ClientState.READY;
        this.points = 0;
        this.achievement = new ArrayList<>();
        this.view = new TextualUI(this);
        rvc = null;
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
            this.serverRMI = (ServerRMI) registry.lookup("server");
            if(serverRMI.isGameCreated() || !serverRMI.isLocked()){
                if(!serverRMI.registerClient(this))
                    throw new FullGameException("The number of players is full");
                return true;
            }
            return false;
        } catch (RemoteException e) {
            e.printStackTrace();
            System.err.println("sdsd");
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
        view.showReceivedBoard(boardView);
    }

    public void receiveSelectedTiles(Tile[] tiles){
        selectedTilesLength = tiles.length;
        view.showSelectedTiles(tiles);
    }

    public void receiveUpdatedShelf(ShelfView shelfView){
        this.shelfView = shelfView;
        view.showShelf(shelfView);
    }

    public void receiveOtherShelf(ShelfView shelfView){

        view.showShelf(shelfView);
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
        view.visualizeTurn(gameView);
    }

    public BoardView getBoard(){
        return board;
    }

    public void run() {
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

    public ShelfView getShelf() {
        return this.shelfView;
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
    public void updateToken(HashMap<String, Token> token) {
        this.tokenInGame= token;
        if(board!=null){
            view.showReceivedBoard(board);
        }

    }
    public HashMap<String , Token> getTokenInGame(){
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

    public String showChat() {
        try {
            return rvc.showChat();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return "";
    }
    public void receiveException(String s, String nickname){
        view.showException(s,nickname);

    }
    public void resetState(ClientState s){
        if(s.equals(ClientState.READY))
                setState(ClientState.POP);
        else
            setState(ClientState.READY);
    }
}


// nel catch devo gestire il fatto che è caduta la connessione, non andare avanti