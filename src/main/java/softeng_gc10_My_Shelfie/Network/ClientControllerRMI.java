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
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class ClientControllerRMI extends UnicastRemoteObject implements Client, Runnable, ClientController {
    private Server serverRMI;
    private String ip;
    private final View view;
    private RemoteViewForClient rvc;
    private final ClientReceiver clientReceiver;

    /**
     * Start the view, create an instance of Client Receiver (that is the state of the client),
     * and start a thread used to check the disconnection
     * @param viewType can be GUI or CLI
     * @param viewGUI object manager of the GUI
     * @param ip ip address of the Server
     * @throws RemoteException If an error occurred in RMI connection
     */
    public ClientControllerRMI(ViewType viewType, GUIManager viewGUI, String ip) throws RemoteException {
        super();
        this.ip = ip;
        new Thread(() -> {
            try {
                this.disconnectedServer();
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
        }).start();

        if(viewType == ViewType.GUI)
            this.view = viewGUI;
        else
            this.view = new TextualUI(this);
        rvc = null;
        //Client.clientRMI.add(this);
        clientReceiver = new ClientReceiver(view);

        run();
    }

    /**
     * Start the view
     */
    public void run() {
        view.run();
    }
    /**
     * Return the client nickname
     * @return client nickname
     */
    @Override
    public String getNickname() {
        return clientReceiver.getNickname();
    }
    /**
     * Set the state of the client
     * @param state (can be READY or POP). Represent the phase of the client turn
     */
    public void setState(ClientState state){
        clientReceiver.setState(state);
    }
    /**
     * Return the state of the client
     * @return (can be READY or POP)
     */
    public ClientState getState(){
        return clientReceiver.getState();
    }

    /**
     * Used to join the game, by creating an RMI registry.
     * Check the state of the creation of the game, and return that to the view
     * @return true, if client has been correctly registered, false if someone else is creating the game
     * @throws NotBoundException if unable to create the connection
     * @throws FullGameException if the game already started this exception is thrown to tell the client
     * that the game is full.
     */
    public boolean sendJoinRequest() throws NotBoundException, FullGameException{
        Registry registry;
        try {
            registry = LocateRegistry.getRegistry(ip,1100);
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
            clientReceiver.receivePoints(points);

    }
    public void receiveFinalPoints(int p, PointsType type){
            clientReceiver.receiveFinalPoints(p, type);
    }
    public void receiveBoard(BoardView boardView) throws RemoteException {
        clientReceiver.receiveBoard(boardView);
    }

    public void receiveSelectedTiles(Tile[] tiles){
            clientReceiver.receiveSelectedTiles(tiles);
    }

    public void receiveUpdatedShelf(ShelfView shelfView){
            clientReceiver.receiveUpdatedShelf(shelfView);
    }


    public void receiveNewShelf(ShelfView shelfView, int np){
            clientReceiver.receiveNewShelf(shelfView, np);
    }

    public boolean setNickname(String nickname){
        clientReceiver.setLocalNickname(nickname);
        try {
            this.rvc = serverRMI.setNickname(nickname, this);
            if(rvc != null && rvc.areYouFirst()){
                clientReceiver.setIAmFirst(true);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return rvc != null;
    }

    public boolean isNotMyTurn() {
        try {
            return !rvc.getTurn().equals(clientReceiver.getNickname());
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return true;
    }

    public boolean iAmFirst() {
        return clientReceiver.getIAmFirst();
    }

    public void setupMatch(int numOfPlayers) {
        try {
            serverRMI.setupMatch(numOfPlayers);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public boolean selectedOrder(int column, int[] listOfIndex) {
        if(clientReceiver.getSelectedTilesLength() == listOfIndex.length) {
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
       clientReceiver.receiveCurrentTurn(gameView);
    }

    public String getCurrentTurn() {
        return clientReceiver.getCurrentTurn();
    }
    public boolean getGameReady(){
        return clientReceiver.getGameReady();
    }

    public BoardView getBoard(){
        return clientReceiver.getBoard();
    }



    @Override
    public void addToken(Token newToken) throws RemoteException {
        clientReceiver.addToken(newToken);
    }

    public void lostToken(Token newToken, String player){
            clientReceiver.lostToken(newToken, player);
    }

    @Override
    public void receivePersonalGoal(Personal pGoal){
        try {
            clientReceiver.receivePersonalGoal(pGoal);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void setPGoal(Personal pGoal) {
        clientReceiver.setPGoal(pGoal);
    }
    public void receivePersonalPoints(int personalPoints) {
        clientReceiver.receivePersonalPoints(personalPoints);
    }

    public Personal getPGoal(){
        return clientReceiver.getPGoal();
    }

    public void receiveSharedGoals(String[] shareds) {
        clientReceiver.receiveSharedGoals(shareds);
    }

    public String[] getSharedGoals() {
        return clientReceiver.getSharedGoals();
    }

    public void setSharedGoals(String[] sharedGoals) {
       clientReceiver.setSharedGoals(sharedGoals);
    }

    public int getCurrentPoints(){
       return clientReceiver.getPoints();
    }
    public ArrayList<Token> getGoalsDone(){
        return clientReceiver.getAchievement();
    }

    public List<ShelfView> getShelf() {
        return clientReceiver.getShelfViews();
    }


    public void setPersonalPoints(int personalPoints) {
       clientReceiver.setPersonalPoints(personalPoints);
    }
    public int getPersonalPoints() {
        return clientReceiver.getPersonalPoints();
    }

    @Override
    public void updateToken(HashMap<String[], Token> token) throws RemoteException {
        clientReceiver.updateToken(token);
    }
    public HashMap<String[],Token> getTokenInGame(){
        return clientReceiver.getTokenInGame();
    }

    @Override
    public void notifyNewMessage(String s) {
        clientReceiver.addToChat(s);
        view.receiveNewMessage();
    }

    public void sendChatMessage(String s, String sendTo) {
        String newMessage;
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        try {
            if(sendTo == null)
                newMessage = dtf.format(now) + " "+ clientReceiver.getNickname() + ": " + s + "\n";
            else
                newMessage = dtf.format(now) + " "+ clientReceiver.getNickname() +" --> "+ sendTo + ": " + s + "\n";
            clientReceiver.addToChat(newMessage);
            rvc.receiveChatMessage(s, sendTo);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
    public void showChat() {
       view.showChat(clientReceiver.getChat());
    }
    public void receiveException(String s, String nickname){
        view.showException(s,nickname);
    }


    public void resetState(ClientState s){
       clientReceiver.resetState(s);
    }

    //metodo per verificare che un client sia ancora connesso, lancia RemoteException altrimenti
    @Override
    public boolean iAmConnected() {
        return true;
    }
    //notifca disconnessione e disconnette il client
    @Override
    public void notifyDisconnection() throws RemoteException {
        view.notifyDisconnection();
        disconnect();
    }

    //disconnetto client
    public void disconnect(){
        System.exit(0);
    }


    @Override
    public void notifyClassification(LinkedHashMap<String, Integer> classification) throws RemoteException{
        view.showClassification(classification);
    }

    @Override
    public void disconnectedServer() throws RemoteException {

        while(true) {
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

    public String[] getAllNicknames(){
        return clientReceiver.getAllNicknames();
    }

}