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
    private String ip;
    private final View view;
    private RemoteViewForClient rvc;
    private final ClientReceiver clientReceiver;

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
        if(viewType == ViewType.CLI)
            run();
    }

    public void run() {
        view.run();
    }

    @Override
    public String getNickname() {
        return clientReceiver.getNickname();
    }

    public void setState(ClientState state){
        clientReceiver.setState(state);
    }

    public ClientState getState(){
        return clientReceiver.getState();
    }

    public boolean sendJoinRequest() throws NotBoundException, FullGameException{
        Registry registry;
        try {
            registry = LocateRegistry.getRegistry(ip,1100);
            System.out.println("no lookup");
            this.serverRMI = (Server) registry.lookup("server");
            System.out.println("lookup");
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
        System.out.println("Stampa");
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
             rvc.showChat(clientReceiver.getNickname());
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
    public void receiveException(String s, String nickname){
        view.showException(s,nickname);
    }

    public void sendChat(String chat) {
        view.showChat(chat);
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

    public void theWinnerIs(String winner) throws RemoteException {
        clientReceiver.theWinnerIs(winner);
    }
}