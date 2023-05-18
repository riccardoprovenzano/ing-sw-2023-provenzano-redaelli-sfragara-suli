package Network;

import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;
import Model.Personal;
import Model.PointsType;
import Model.Tile;
import Model.Token;
import Network.Messages.*;
import View.TextualUI;
import View.View;

import java.io.*;
import java.net.Socket;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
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
    private HashMap<String, Token> tokenInGame;
    private ClientState turnState;
    private String[] sharedGoals;
    private Personal pGoal;
    private int selectedTilesLength;
    private int points;
    private int personalPoints;
    private ShelfView shelfView;
    private boolean gameReady;

    public ClientControllerSocket(String address, int port) {
        gameReady = true;
        this.address = address;
        this.port = port;
        turnState = ClientState.READY;
        this.points = 0;
        this.achievement = new ArrayList<>();
        this.view = new TextualUI(this);
        new Thread(() ->view.run()).start();
    }

    public void run(){
        while(true){
            try {
                Message msg = (Message) in.readObject();
                msg.execute(this);
            } catch (IOException e) {
                e.printStackTrace();
                System.exit(1);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                System.exit(1);

            }
        }
    }



    @Override
    public void setState(ClientState state) {

    }

    @Override
    public ClientState getState() {
        return null;
    }

    @Override
    public boolean sendJoinRequest() throws NotBoundException, FullGameException {
        try {
            socket = new Socket(address, port);
            System.out.println("Connected");

            in = new ObjectInputStream(socket.getInputStream());

            out = new ObjectOutputStream(socket.getOutputStream());

        } catch (IOException e) {
            throw new NotBoundException();
        }

        try {
            int outcome = in.readInt();
            System.out.println("Connessione: "+outcome);
            if(outcome==1) //client registered
                return true;
            else if (outcome==0) //someone else is creating the lobby
                return false;
            else if (outcome==-1){ //game already started
                /*
                in.close();
                out.close();
                socket.close();

                 */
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
            System.out.println("Client "+socket.isClosed());
            int r = in.readInt();
            System.out.println("nick: "+r);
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
    public void setLocalNickname(String nickname) {

    }

    @Override
    public boolean isNotMyTurn() {
        boolean result = false;
        try {
            out.writeObject(new TurnMessage());
            out.reset();
            out.flush();
            int r = in.readInt();
            if(r==1)
                return true;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public boolean iAmFirst() {
        /*
        try {
            out.writeObject(new IAmFirstMessage(nickname));
            out.reset();
            out.flush();
            if(in.readInt()==1) {
                System.out.printf("ASA");
                //new Thread(this::run).start();
                return true;
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
       // new Thread(this::run).start();
        return false;*/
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
            e.printStackTrace();
        }
    }

    @Override
    public String getNickname() {
        return null;
    }

    @Override
    public void receiveBoard(BoardView boardView) throws RemoteException {
        this.board = boardView;
        System.out.println("ReceiveBoard");
        if(gameReady)
            view.updatePanel();
    }

    @Override
    public void receiveSelectedTiles(Tile[] tiles) throws RemoteException {

    }

    @Override
    public void receiveUpdatedShelf(ShelfView shelfView) throws RemoteException {

    }

    @Override
    public void receiveCurrentTurn(GameView gameView) {

    }

    @Override
    public void receivePoints(int points) throws RemoteException {

    }

    @Override
    public void receiveFinalPoints(int points, PointsType type) throws RemoteException {

    }

    @Override
    public void addToken(Token newToken) throws RemoteException {

    }

    @Override
    public void lostToken(Token t, String player) throws RemoteException {

    }

    @Override
    public void receivePersonalGoal(Personal pGoal) throws RemoteException {

    }

    @Override
    public void receivePersonalPoints(int personalPoints) throws RemoteException {

    }

    @Override
    public void receiveSharedGoals(String[] shareds) throws RemoteException {

    }

    @Override
    public void theWinnerIs(String winner) throws RemoteException {

    }

    @Override
    public void updateToken(HashMap<String[], Token> token) throws RemoteException {

    }

    @Override
    public HashMap<String[], Token> getTokenInGame() {
        return null;
    }

    @Override
    public void resetState(ClientState state) {

    }

    @Override
    public void notifyNewMessage() throws RemoteException {

    }

    @Override
    public void receiveNewShelf(ShelfView shelfView, int np) throws RemoteException {

    }

    @Override
    public void receiveException(String s, String nickname) throws RemoteException {

    }

    @Override
    public void sendChat(String chat) throws RemoteException {

    }

    @Override
    public BoardView getBoard() {
        return null;
    }

    @Override
    public void setPGoal(Personal pGoal) {

    }

    @Override
    public Personal getPGoal() {
        return null;
    }

    @Override
    public String[] getSharedGoals() {
        return new String[0];
    }

    @Override
    public void setSharedGoals(String[] sharedGoals) {

    }

    @Override
    public int getCurrentPoints() {
        return 0;
    }
    public String getCurrentTurn(){
        return "";
    }

    @Override
    public ArrayList<Token> getGoalsDone() {
        return null;
    }

    @Override
    public List<ShelfView> getShelf() {
        return null;
    }

    @Override
    public void setPersonalPoints(int personalPoints) {

    }

    @Override
    public int getPersonalPoints() {
        return 0;
    }

    @Override
    public void sendChatMessage(String s) {
        try {
            out.writeObject(new RequestChatMessage(s));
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

    }
    //fine gioco: chiudo connessione client
    @Override
    public void close() throws RemoteException {

    }
    //disconnetto client
    @Override
    public void disconnect() {

    }
}
