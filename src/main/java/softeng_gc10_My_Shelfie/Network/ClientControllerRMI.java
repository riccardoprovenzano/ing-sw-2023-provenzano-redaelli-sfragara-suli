package softeng_gc10_My_Shelfie.Network;

import softeng_gc10_My_Shelfie.Model.ModelView.BoardView;
import softeng_gc10_My_Shelfie.Model.ModelView.GameView;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.View.GUIManager;
import softeng_gc10_My_Shelfie.View.TextualUI;
import softeng_gc10_My_Shelfie.Model.Personal;
import softeng_gc10_My_Shelfie.Model.PointsType;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;
import softeng_gc10_My_Shelfie.View.View;
import softeng_gc10_My_Shelfie.View.ViewType;


import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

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
    private boolean gameReady;

    public ClientControllerRMI(ViewType viewType) throws RemoteException {
        super();
        new Thread(() -> {
            try {
                this.disconnectedServer();
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
        }).start();
        turnState = ClientState.READY;
        iAmFirst = false;
        this.points = 0;
        this.achievement = new ArrayList<>();
        if(viewType == ViewType.GUI)
            this.view = new GUIManager();
        else
            this.view = new TextualUI(this);
        rvc = null;
        this.shelfViews = new ArrayList<>();
        gameReady = false;
        Client.clientRMI.add(this);
        if(viewType == ViewType.CLI)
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
            //e.printStackTrace();
            System.err.println("Error remote.");
        }
        return false;
    }
    @Override
    public void receivePoints(int points){
        this.points = points;
        //view.showPoints(points);
    }
    public void receiveFinalPoints(int p, PointsType type){
        this.points += p;
        view.showFinalPoints(p, type, points);
    }
    public void receiveBoard(BoardView boardView) throws RemoteException {
        this.board = boardView;
        //if(gameReady)
        //    view.updateScene();
    }

    public void receiveSelectedTiles(Tile[] tiles){
        selectedTilesLength = tiles.length;
        view.showSelectedTiles(tiles);
    }

    public void receiveUpdatedShelf(ShelfView shelfView){
        if(shelfView != null)
            for(ShelfView s : this.shelfViews){
                if(s.getNickname().equals(shelfView.getNickname()))
                    shelfViews.set(shelfViews.indexOf(s),shelfView);
            }
        //if(gameReady)
        //    view.updateScene();
    }


    public void receiveNewShelf(ShelfView shelfView, int np){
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
        //if(shelfViews.size() == np) {
        //    if(gameReady)
        //        view.updateScene();
        //}
    }

    public boolean setNickname(String nickname){
        this.nickname = nickname;
        try {
            this.rvc = serverRMI.setNickname(nickname, this);
            if(rvc != null && rvc.areYouFirst()){
                iAmFirst = true;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return rvc != null;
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
        return iAmFirst;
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
        gameReady = true;
    }

    public boolean getGameReady(){
        return gameReady;
    }

    public String getCurrentTurn() {
        return currentTurn;
    }

    public BoardView getBoard(){
        return board;
    }

    public void run() {
        view.run();
    }

    @Override
    public void addToken(Token newToken) throws RemoteException {
        achievement.add(newToken);
        //if(gameReady)
        //    view.updateScene();
    }

    public void lostToken(Token newToken, String player){
        view.lostToken(newToken, player);
    }

    @Override
    public void receivePersonalGoal(Personal pGoal){
        setPGoal(pGoal);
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


    public void setPersonalPoints(int personalPoints) {
        this.personalPoints = personalPoints;
    }
    public int getPersonalPoints() {
        return personalPoints;
    }

    @Override
    public void updateToken(HashMap<String[], Token> token) throws RemoteException {
        this.tokenInGame = token;
        //if(gameReady)
        //    view.updateScene();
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

    public void resetState(ClientState s){
        if(s.equals(ClientState.READY))
                setState(ClientState.POP);
        else
            setState(ClientState.READY);
    }

    //metodo per verificare che un client sia ancora connesso, lancia RemoteException altrimenti
    @Override
    public boolean iAmConnected() {
        return true;
    }
    //notifca disconnessione e disconnette il client
    @Override
    public void notifyDisconnection() throws RemoteException {
        for(ClientControllerSocket clientControllerSocket: Client.clientSocket){
            clientControllerSocket.notifyDisconnection();
        }
        view.notifyDisconnection();
        disconnect();
    }
    //fine del gioco: passo dal server per rimuovere client dalla lista e quando è vuota chiudo il server
    @Override
    public void close() throws RemoteException {
        serverRMI.close();
    }
    //disconnetto client
    public void disconnect(){
        System.exit(0);
    }

    @Override
    public void notifyClassification(LinkedHashMap<String, Integer> classification) throws RemoteException {
        view.showClassification(classification);
    }

    @Override
    public void disconnectedServer() throws RemoteException {

        while (true) {
            try {
                if(serverRMI!=null)
                    serverRMI.connected();
            }catch (RemoteException e){
                view.notifyDisconnection();
                disconnect();
            }
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void theWinnerIs(String winner) throws RemoteException {
        //view.winnerPanel(winner);
    }

}


// show chat deve seguire il pattern mvc come tutti