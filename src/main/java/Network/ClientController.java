package Network;

import Model.*;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;
import View.TextualUI;
import View.View;


import javax.naming.InsufficientResourcesException;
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
    private final ArrayList<Token> achievement;
    private BoardView board;
    private ClientState turnState;
    private String[] sharedGoals;
    private Personal pGoal;
    private int selectedTilesLength;
    private int points;
    private ShelfView shelfView;

    private RemoteViewForClient rvc;

    public ClientController() throws RemoteException {
        turnState = ClientState.READY;
        this.points = 0;
        this.achievement = new ArrayList<>();
        this.view = new TextualUI(this);
        rvc = null;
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

    public boolean sendJoinRequest() throws RemoteException, NotBoundException, FullGameException{
        Registry registry = LocateRegistry.getRegistry("localhost",1099);
        this.server = (Server) registry.lookup("server");
        if(server.isGameCreated() || !server.isLocked()){
            if(!server.registerClient(this))
                throw new FullGameException("The number of players is full");
            return true;
        }
        return false;
    }
    @Override
    public void receivePoints(int points){
        this.points = points;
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
        this.shelfView = shelfView;
        view.showShelf(shelfView);
    }

    public boolean setNickname(String nickname) throws IOException {
        this.nickname = nickname;
        this.rvc = server.setNickname(nickname, this);
        return rvc != null;
    }

    public boolean isMyTurn() throws RemoteException {
        return rvc.getTurn().equals(nickname);
    }

    public boolean iAmFirst() throws RemoteException {
        return rvc.areYouFirst();
    }

    public void setupMatch(int numOfPlayers) throws RemoteException {
        server.setupMatch(this, numOfPlayers);
    }

    public void endTurn() throws RemoteException {
        rvc.endTurn();
    }

    public boolean selectedOrder(int column, int[] listOfIndex) throws InsufficientResourcesException, RemoteException {
        if(selectedTilesLength == listOfIndex.length) {
            rvc.selectedOrder(column, listOfIndex);
            return true;
        }
        return false;
    }

    public void pickTiles(int x, int y, char direction, int num) throws RemoteException, InsufficientResourcesException {
        rvc.pickTiles(x,y,direction,num);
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

    public ShelfView getShelf() {
        return this.shelfView;
    }

    public void youAreTheWinner(String winner){
        view.youAreTheWinner(winner);
    }
    public void theWinnerIs(String winner){
        view.theWinnerIs(winner);
    }

}


//sistemare "eccezioni" pop board: fatto-> 1)scelta sbagliata delle tessere, errori gestiti in Board(meglio se comunico l'errore specifico?)
                                        // 2)formato sbagliato
                                        // 3)gli chiedo di prendere meno tessere se nella shelf non ha abbastanza spazio, errore gestito in Game
//controllare che non posso inserire nella shelf più elementi di quelli che posso: fatto-> 1)valori sbagliati (IndexArrayOutOfBounds)
                                                                                        // 2)non c'è abbastanza spazio nella colonna selezionata
//controllare se inserisco indici fuori dal bound: ok pick and insert
//-i [1,2,3][4,5] errore? no
//non finisce la partita: risolto
//è corretto che il personal goal venga notificato e aggiornato solo alla fine? sì
//sistemare conteggio finale punti: fatto -> sistemati alcuni Shared

//mettere colori su personal goal : Done ed è cazzo bellissima
//sistemare visualizzazione shelf (con colori e ordinata bene sulle colonne): Done ed è cazzo stupenda


//da mandare agli altri giocatori sia il nome di chi ha completato l'obiettivo e anche il nuovo punteggio del common goal
//token fine partita

//non far collegare più client del dovuto
