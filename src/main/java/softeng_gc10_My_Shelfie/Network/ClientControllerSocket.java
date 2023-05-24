package softeng_gc10_My_Shelfie.Network;

import softeng_gc10_My_Shelfie.Model.ModelView.BoardView;
import softeng_gc10_My_Shelfie.Model.ModelView.GameView;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.Personal;
import softeng_gc10_My_Shelfie.Model.PointsType;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;
import softeng_gc10_My_Shelfie.Network.Messages.*;
import softeng_gc10_My_Shelfie.View.TextualUI;
import softeng_gc10_My_Shelfie.View.View;

import java.io.*;
import java.net.Socket;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;


public class ClientControllerSocket implements ClientController, Client {
    private boolean iAmFirst = false;
    private String address;
    private int port;
    private Socket socket = null;
    private ObjectInputStream in = null;
    private ObjectOutputStream out = null;
    private View view;
    private String nickname;
    private ArrayList<Token> achievement;
    private BoardView board;
    private HashMap<String[], Token> tokenInGame;
    private ClientState turnState;
    private String currentTurn;
    private String[] sharedGoals;
    private Personal pGoal;
    private int selectedTilesLength;
    private int points;
    private int personalPoints;
    private  List<ShelfView> shelfViews;
    private boolean gameReady;

    public ClientControllerSocket(String address, int port) {
        this.address = address;
        this.port = port;
        turnState = ClientState.READY;
        this.points = 0;
        this.achievement = new ArrayList<>();
        this.shelfViews = new ArrayList<>();
        this.view = new TextualUI(this);
        Client.clientSocket.add(this);
        new Thread(() ->view.run()).start();
    }

    public void run(){
        while(true){
            try {
                Message msg = (Message) in.readObject();
                msg.execute(this);
            } catch (IOException | ClassNotFoundException e) {
                for(ClientControllerRMI clientControllerRMI : Client.clientRMI){
                    try {
                        clientControllerRMI.notifyDisconnection();
                    }catch (RemoteException ex){
                        ex.printStackTrace();
                    }
                }
                System.err.println("Someone disconnected.");
                System.exit(1);
            }
        }
    }

    @Override
    public void setState(ClientState state) {
        this.turnState = state;
    }

    @Override
    public ClientState getState() {
        return this.turnState;
    }

    @Override
    public boolean sendJoinRequest() throws NotBoundException, FullGameException {
        try {
            socket = new Socket(address, port);

            in = new ObjectInputStream(socket.getInputStream());

            out = new ObjectOutputStream(socket.getOutputStream());

        } catch (IOException e) {
            throw new NotBoundException();
        }

        try {
            int outcome = in.readInt();
            if(outcome==1) //client registered
                return true;
            else if (outcome==0) //someone else is creating the lobby
                return false;
            else if (outcome==-1){ //game already started
                in.close();
                out.close();
                socket.close();

                throw new FullGameException("The number of players is full");
            }

        } catch (IOException e) {
            System.err.println("Unable to read from Stream");
            return false;
        }
        return false;
    }

    @Override
    public boolean setNickname(String nickname) {
        this.nickname = nickname;
        try {
            out.writeObject(new SetNicknameMessage(nickname));
            out.reset();
            out.flush();
            int r = in.readInt();
            if(r == 2)
                iAmFirst = true;
            return r == 1 || r == 2;
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }
        return true;
    }


    @Override
    public boolean isNotMyTurn() {
        if(currentTurn.equals(nickname))
            return false;
        return true;
    }

    @Override
    public boolean iAmFirst() {
        new Thread(this::run).start();
        return iAmFirst;
    }

    @Override
    public void setupMatch(int numOfPlayers) {
        try {
            out.writeObject(new SetupGameMessage(numOfPlayers));
            out.reset();
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

    }

    @Override
    public void endTurn() {
        try{
            out.writeObject(new EndTurnMessage());
            out.reset();
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }

    }

    @Override
    public boolean selectedOrder(int column, int[] listOfIndex) {
        if(selectedTilesLength == listOfIndex.length) {
            try {
                out.writeObject(new ChooseOrderMessage(column, listOfIndex));
                out.reset();
                out.flush();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return true;
        }
        return false;
    }

    @Override
    public void pickTiles(int x, int y, char direction, int num) {
        Message pickTilesMessage = new PickTilesMessage(x, y, direction, num);
        try{
            out.writeObject(pickTilesMessage);
            out.reset();
            out.flush();
        }catch (IOException e){
            try {
                out.writeObject(new NotifyDisconnectionMessage());
                e.printStackTrace();
            }catch (IOException ex){
                System.exit(1);
            }
        }
    }

    @Override
    public String getNickname() {
        return nickname;
    }

    @Override
    public void receiveBoard(BoardView boardView) throws RemoteException {
        this.board = boardView;
        if(gameReady)
            view.updateScene();
    }

    @Override
    public void receiveSelectedTiles(Tile[] tiles) throws RemoteException {
        selectedTilesLength = tiles.length;
        view.showSelectedTiles(tiles);
    }

    @Override
    public void receiveUpdatedShelf(ShelfView shelfView) throws RemoteException {
        if(shelfView != null)
            for(ShelfView s : this.shelfViews){
                if(s.getNickname().equals(shelfView.getNickname()))
                    shelfViews.set(shelfViews.indexOf(s),shelfView);
            }
        if(gameReady)
            view.updateScene();
    }

    @Override
    public void receiveCurrentTurn(GameView gameView) {
        this.currentTurn = gameView.getPlayerInTurn();
        gameReady = true;
        if(gameReady)
            view.updateScene();
    }

    public boolean getGameReady(){
        return gameReady;
    }

    @Override
    public void receivePoints(int points) throws RemoteException {
        this.points = points;
        if(gameReady)
            view.updateScene();
    }

    @Override
    public void receiveFinalPoints(int points, PointsType type) throws RemoteException {
        this.points += points;
        view.showFinalPoints(points, type, this.points);
    }

    @Override
    public void addToken(Token newToken) throws RemoteException {
        achievement.add(newToken);
        if(gameReady)
            view.updateScene();
    }

    @Override
    public void lostToken(Token t, String player) throws RemoteException {
        view.lostToken(t, player);
    }

    @Override
    public void receivePersonalGoal(Personal pGoal) throws RemoteException {
        this.pGoal = pGoal;
        if(gameReady)
            view.updateScene();
    }

    @Override
    public void receivePersonalPoints(int personalPoints) throws RemoteException {
        this.personalPoints = personalPoints;
        if(gameReady)
            view.updateScene();
    }

    @Override
    public void receiveSharedGoals(String[] shareds) throws RemoteException {
        this.sharedGoals = shareds;
        if(gameReady)
            view.updateScene();
    }

    @Override
    public void theWinnerIs(String winner) throws RemoteException {
        view.winnerPanel(winner);
    }

    @Override
    public void updateToken(HashMap<String[], Token> token) throws RemoteException {
        this.tokenInGame = token;
        if(gameReady)
            view.updateScene();
    }

    @Override
    public HashMap<String[], Token> getTokenInGame() {
        return tokenInGame;
    }

    @Override
    public void resetState(ClientState state) {
        if(state.equals(ClientState.READY))
            setState(ClientState.POP);
        else
            setState(ClientState.READY);
    }

    @Override
    public void notifyNewMessage() throws RemoteException {
        System.out.println("You received a new message");
    }

    @Override
    public void receiveNewShelf(ShelfView shelfView, int np) throws RemoteException {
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
        if(shelfViews.size() == np) {
            if(gameReady)
                view.updateScene();
        }

    }

    @Override
    public void receiveException(String s, String nickname) throws RemoteException {
        view.showException(s,nickname);
    }

    @Override
    public void sendChat(String chat) throws RemoteException {

    }

    @Override
    public BoardView getBoard() {
        return board;
    }

    @Override
    public void setPGoal(Personal pGoal) {
        this.pGoal = pGoal;
    }

    @Override
    public Personal getPGoal() {
        return pGoal;
    }

    @Override
    public String[] getSharedGoals() {
        return sharedGoals;
    }

    @Override
    public void setSharedGoals(String[] sharedGoals) {
        this.sharedGoals = sharedGoals;
    }

    @Override
    public int getCurrentPoints() {
        return this.points;
    }
    public String getCurrentTurn(){
        return currentTurn;
    }

    @Override
    public ArrayList<Token> getGoalsDone() {
        return this.achievement;
    }

    @Override
    public List<ShelfView> getShelf() {
        return shelfViews;
    }

    @Override
    public void setPersonalPoints(int personalPoints) {
        this.personalPoints = personalPoints;
    }

    @Override
    public int getPersonalPoints() {
        return this.personalPoints;
    }

    @Override
    public void sendChatMessage(String s) {
        try {
            out.writeObject(new RequestChatMessage(s));
            out.reset();
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void showChat() {
        try {
            out.writeObject(new ShowChatMessage());
            out.reset();
            out.flush();
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    /*public void sendChat(String chat){
       // view.receiveChat(chat);
    }

     */

    //verifico se client è connesso
    @Override
    public boolean iAmConnected() throws RemoteException {
        return true;
    }
    //disconnessione di un client: notifico
    @Override
    public void notifyDisconnection() throws RemoteException {
        System.err.println("Someone disconnected.");
        disconnect();
    }
    //fine gioco: chiudo connessione client
    @Override
    public void close() throws RemoteException {

    }

    @Override
    public void notifyClassification(LinkedHashMap<String, Integer> classification) throws RemoteException {

    }

    @Override
    public void disconnectedServer() throws RemoteException {

    }

    //disconnetto client
    @Override
    public void disconnect() {
        System.exit(0);
    }

}
