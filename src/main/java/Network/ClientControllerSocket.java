package Network;

import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;
import Model.Personal;
import Model.PointsType;
import Model.Tile;
import Model.Token;
import View.TextualUI;
import View.View;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class ClientControllerSocket implements ClientController, Client {
    private String address;
    private int port;
    private Socket socket = null;
    private DataInputStream input = null;
    private DataOutputStream out = null;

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


    public ClientControllerSocket(String address, int port) {
        this.address = address;
        this.port = port;
        turnState = ClientState.READY;
        this.points = 0;
        this.achievement = new ArrayList<>();
        this.view = new TextualUI(this);
        view.run();
    }


    public void run() {
        try {
            String line = input.readLine();
            out.writeBytes(line);

            input.close();
            out.close();
            socket.close();
        }
        catch (IOException u) {
            System.out.println(u);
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

            input = new DataInputStream(System.in);

            out = new DataOutputStream(
                    socket.getOutputStream());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return true;
    }

    @Override
    public boolean setNickname(String nickname) {
        return false;
    }

    @Override
    public void setLocalNickname(String nickname) {

    }

    @Override
    public boolean isNotMyTurn() {
        return false;
    }

    @Override
    public boolean iAmFirst() {
        return false;
    }

    @Override
    public void setupMatch(int numOfPlayers) {

    }

    @Override
    public void endTurn() {

    }

    @Override
    public boolean selectedOrder(int column, int[] listOfIndex) {
        return false;
    }

    @Override
    public void pickTiles(int x, int y, char direction, int num) {

    }

    @Override
    public String getNickname() {
        return null;
    }

    @Override
    public void receiveBoard(BoardView boardView) throws RemoteException {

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
    public void updateToken(HashMap<String, Token> token) throws RemoteException {

    }

    @Override
    public HashMap<String, Token> getTokenInGame() {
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

    }

    @Override
    public String showChat() {
        return null;
    }
}
