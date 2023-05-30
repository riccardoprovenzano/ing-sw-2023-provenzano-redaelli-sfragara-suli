package softeng_gc10_My_Shelfie.Network;

import softeng_gc10_My_Shelfie.Model.ModelView.BoardView;
import softeng_gc10_My_Shelfie.Model.ModelView.GameView;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.Personal;
import softeng_gc10_My_Shelfie.Model.PointsType;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;
import softeng_gc10_My_Shelfie.Network.Messages.*;
import softeng_gc10_My_Shelfie.View.*;
import softeng_gc10_My_Shelfie.View.TextualUI;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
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
    private ClientReceiver clientReceiver;

    public ClientControllerSocket(String address, int port, ViewType typeView , GUIManager viewGui) {
        this.address = address;
        this.port = port;
        if(typeView.equals(ViewType.CLI)){
            this.view = new TextualUI(this);
        }else{
            this.view = viewGui;
        }

        clientReceiver = new ClientReceiver(view);
        //Client.clientSocket.add(this);
        if(typeView.equals(ViewType.CLI)){
            new Thread(() ->view.run()).start();
        }

    }

    public void run(){
        while(true){
            try {
                Message msg = (Message) in.readObject();
                msg.execute(this);
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Someone disconnected. Game over.");
                System.exit(1);
            }
        }
    }

    @Override
    public void setState(ClientState state) {
        clientReceiver.setState(state);
    }

    @Override
    public ClientState getState() {
        return clientReceiver.getState();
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
            else if (outcome==-2){ //game already started
                System.out.println("inizio chiusura");
                in.close();
                out.close();
                socket.close();
                System.out.println("Fine chiusura");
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
        clientReceiver.setLocalNickname(nickname);
        try {
            out.writeObject(new SetNicknameMessage(nickname));
            out.reset();
            out.flush();
            int r = in.readInt();
            if(r == 2)
                clientReceiver.setIAmFirst(true);
            return r == 1 || r == 2;
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }
        return true;
    }


    @Override
    public boolean isNotMyTurn() {
        if(clientReceiver.getCurrentTurn().equals(clientReceiver.getNickname()))
            return false;
        return true;
    }

    @Override
    public boolean iAmFirst() {
        new Thread(this::run).start();
        return clientReceiver.getIAmFirst();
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
        if(clientReceiver.getSelectedTilesLength() == listOfIndex.length) {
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
    public void receiveCurrentTurn(GameView gameView) {
        clientReceiver.receiveCurrentTurn(gameView);
    }

    @Override
    public String getNickname() {
        return clientReceiver.getNickname();
    }

    @Override
    public void receiveBoard(BoardView boardView) throws RemoteException {
        clientReceiver.receiveBoard(boardView);
    }

    @Override
    public void receiveSelectedTiles(Tile[] tiles) throws RemoteException {
        clientReceiver.receiveSelectedTiles(tiles);
    }

    @Override
    public void receiveUpdatedShelf(ShelfView shelfView) throws RemoteException {
        clientReceiver.receiveUpdatedShelf(shelfView);
    }

    public boolean getGameReady(){
        return clientReceiver.getGameReady();
    }

    @Override
    public void receivePoints(int points) throws RemoteException {
        clientReceiver.receivePoints(points);
    }

    @Override
    public void receiveFinalPoints(int points, PointsType type) throws RemoteException {
        clientReceiver.receiveFinalPoints(points, type);
    }

    @Override
    public void addToken(Token newToken) throws RemoteException {
        clientReceiver.addToken(newToken);
    }

    @Override
    public void lostToken(Token t, String player) throws RemoteException {
        clientReceiver.lostToken(t,player);
    }

    @Override
    public void receivePersonalGoal(Personal pGoal) throws RemoteException {
        clientReceiver.receivePersonalGoal(pGoal);
    }

    @Override
    public void receivePersonalPoints(int personalPoints) throws RemoteException {
       clientReceiver.receivePersonalPoints(personalPoints);
    }

    @Override
    public void receiveSharedGoals(String[] shareds) throws RemoteException {
        clientReceiver.receiveSharedGoals(shareds);
    }

    @Override
    public void theWinnerIs(String winner) throws RemoteException {
       clientReceiver.theWinnerIs(winner);
    }

    @Override
    public void updateToken(HashMap<String[], Token> token) throws RemoteException {
       clientReceiver.updateToken(token);
    }

    @Override
    public HashMap<String[], Token> getTokenInGame() {
        return clientReceiver.getTokenInGame();
    }

    @Override
    public void resetState(ClientState state) {
       clientReceiver.resetState(state);
    }

    @Override
    public void notifyNewMessage() throws RemoteException {
        System.out.println("You received a new message");
    }

    @Override
    public void receiveNewShelf(ShelfView shelfView, int np) throws RemoteException {
        clientReceiver.receiveNewShelf(shelfView, np);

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
        return clientReceiver.getBoard();
    }

    @Override
    public void setPGoal(Personal pGoal) {
        clientReceiver.setPGoal(pGoal);
    }

    @Override
    public Personal getPGoal() {
        return clientReceiver.getPGoal();
    }

    @Override
    public String[] getSharedGoals() {
        return clientReceiver.getSharedGoals();
    }

    @Override
    public void setSharedGoals(String[] sharedGoals) {
        clientReceiver.setSharedGoals(sharedGoals);
    }

    @Override
    public int getCurrentPoints() {
        return clientReceiver.getPoints();
    }
    public String getCurrentTurn(){
        return clientReceiver.getCurrentTurn();
    }

    @Override
    public ArrayList<Token> getGoalsDone() {
        return clientReceiver.getAchievement();
    }

    @Override
    public List<ShelfView> getShelf() {
        return clientReceiver.getShelfViews();
    }

    @Override
    public void setPersonalPoints(int personalPoints) {
        clientReceiver.setPersonalPoints(personalPoints);
    }

    @Override
    public int getPersonalPoints() {
        return clientReceiver.getPersonalPoints();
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
