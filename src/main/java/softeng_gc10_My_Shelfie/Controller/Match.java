package softeng_gc10_My_Shelfie.Controller;

import softeng_gc10_My_Shelfie.Listener.ClientListener;
import softeng_gc10_My_Shelfie.Model.*;
import softeng_gc10_My_Shelfie.Model.CommonGoals.Shared;
import softeng_gc10_My_Shelfie.Model.Coordinate;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class Match implements Serializable {
    //attributes
    private final Game model;
    private int numberOfPlayers;
    private final ArrayList<ClientListener> waitingListeners;
    private boolean someoneHasFinished;
    private boolean createGameLock;

    //constructor

    /**
     * Constructor Match creates a new Match instance.
     * @param model object game to get references
     */
    public Match(Game model) {
        this.model = model;
        this.waitingListeners = new ArrayList<>();
        this.numberOfPlayers = 0;
        this.someoneHasFinished = false;
    }

    //methods

    //game stages

    /**
     * Setups player with nickname and creating their listeners
     * @param nickname player's nickname
     * @param clientListener ClientListener
     * @return player's nickname already used? false : true
     */
    public boolean setupPlayer(String nickname, ClientListener clientListener) {
        if(checkExistingPlayer(nickname))
            return false;
        waitingListeners.add(clientListener);
        int randLine;
        do{
            randLine = (int) (Math.random() * 12);
            }while(model.getPIndex().contains(randLine));
        model.setPIndex(randLine);
        Player player = new Player(nickname, randLine);
        model.addPlayer(player);
        if(model.getPlayers().size() == 1){
            model.getPlayers().get(0).setFirstPlayer();
            model.setTurn(model.getPlayers().get(0));
        }

        return true;
    }

    /**
     * Start the game if the number of players is reached
     */
    public void checkStartGame(){
        if(model.getPlayers().size() == numberOfPlayers){
            startGame();
        }
    }

    /**
     * Checks if the given nickname is already used by another player
     * @param nickname nickname to check
     * @return true if no one uses the same nickname, otherwise return false
     */
    public boolean checkExistingPlayer(String nickname){
        for(Player p : model.getPlayers()) {
            if(p.getNickname().equals(nickname))
                return true;
        }
        return false;
    }

    /**
     * @return number of players
     */
    public int getNumberOfPlayers()
    {
        return numberOfPlayers;
    }

    /**
     * Creates and starts the game by sending to all players the various elements and information
     * of the match. And finally sets the turn.
     */
    private void startGame() {
        model.createGame(numberOfPlayers);
        linkListeners();
        model.sendToken();
        model.sendShelves();
        model.sendPersonalGoal();
        model.sendShared();
        model.sendBoard();
        model.setTurn(model.getTurn());

    }

    /**
     * Checks if the given nickname is equals to first player's nickname
     * @param nickname nickname to check
     * @return true if the first player has the given nickname, otherwise return false
     */
    public boolean areYouFirst(String nickname){
        if(model.getPlayers().size()==0)
            return true;
        else
            return model.getPlayers().get(0).getNickname().equals(nickname);
    }

    /**
     * Adds all the listeners to their right entity of the game
     */
    public void linkListeners(){
        List<Player> players = model.getPlayers();
        for(ClientListener listener : waitingListeners){
            model.getGameBoard().addListener(listener);
            model.addListener(listener);
            for (Player player : players) {
                player.getPlayerShelf().addListener(listener);
                if (listener!= null && listener.getNickname().equals(player.getNickname())) {
                    player.addListener(listener);
                }
            }
        }
    }

    /**
     * Set numberOfPlayers
     * @param numberOfPlayers int
     */
    public void setupMatch(int numberOfPlayers) {
        this.numberOfPlayers = numberOfPlayers;
    }

    /**
     * @return Is the number of players different from 0? true : false
     */
    public boolean isGameCreated(){
        return numberOfPlayers != 0;
    }

    /**
     * Checks if the game is created and full
     * @return true if game is created and full, otherwise return false
     */
    public boolean isGameFull(){
        return numberOfPlayers == model.numPlayers() && isGameCreated();
    }

    /**
     * Calls for the method that pops the board
     * @param coordinate starting coordinates
     * @param dir direction
     * @param num number of tiles picked
     */
    public void pickTiles(Coordinate coordinate, char dir, int num) {
        model.popBoard(coordinate, dir, num);
    }

    /**
     * Calls the method to insert tiles in player in turn's shelf and checks if:
     * * any common goal was achieved
     * * they finished the shelf and were the first one (in this case sets the current round as the last one)
     * * it is the last round, for each player checks:
     * * * the personal goal
     * * * the adjacent tiles of the same color
     * Sends personal points and if insertInShelf was successful advances the turn
     * @param column selected for insertion
     * @param toBeInserted order of the tiles
     */
    public void insertInShelf(int column, int [] toBeInserted) {
        final Player playerTurn = model.getTurn();
        HashMap<Shared, ArrayList<Player>> shared = model.getSharedGoal();

        boolean insert = model.insertInShelf(column, toBeInserted, playerTurn);

        //create methods to check pattern e array loop
        for (Shared value : shared.keySet()) {
            checkSharedGoal(value);
        }

        if(!someoneHasFinished && playerTurn.getPlayerShelf().isFull()){ //winner found
            model.getTurn().addFinalPoints(1, PointsType.COMPLETESHELF);
            model.setEndPoint(model.getGameBoard().takeEndPoint());

            model.setLastRound();
            someoneHasFinished = true;
        }

        if(model.lastRound() && model.advanceTurn().isFirstPlayer()) {
            for(Player player : model.getPlayers()){ //controls all personal goals and updates the score
                int personalPoints = player.getPersonalGoal().matchingTile(player.getPlayerShelf());
                player.addFinalPoints(personalPoints, PointsType.PERSONAL);
                int adjacentPoints = player.getPlayerShelf().assignPoints();
                player.addFinalPoints(adjacentPoints, PointsType.ADJACENT);
            }
        }

        model.sendPersonalPoints(playerTurn);

        if(insert){
            advanceTurn();
        }

    }

    /**
     * Manages the advancement of the turn, if it is the last round and the next turn is the first player
     * the game ends, otherwise it goes one with the next in turn
     */
    public void advanceTurn() {
        if(model.lastRound() && model.advanceTurn().isFirstPlayer()){
            model.endGame();
        }else{
            model.setTurn(model.advanceTurn());
        }

    }

    /**
     * Receives message chat from player
     * @param m sent message
     * @param nickname player that sent message
     * @param sendTo player's nickname to send message
     */
    public void receiveChatMessage(String m, String nickname, String sendTo) {
        model.receiveChatMessage(m,nickname, sendTo);
    }

    /**
     * Checks if the player in turn made the given common goal, in this case calls model method to update
     * game status
     * @param shared common goal to check
     */
    private void checkSharedGoal(Shared shared){
        Player playerTurn = model.getTurn();
        if(!model.getPlayersShared(shared).contains(playerTurn)){
            if(shared.checkPattern(playerTurn.getPlayerShelf())){
                model.addPlayersShared(playerTurn, shared);
            }
        }
    }

    /**
     * @return player in turn
     */
    public Player getTurn(){
        return model.getTurn();
    }

    /**
     * @return true if someone is creating the game, otherwise false
     */
    public synchronized boolean isLocked() {
        if(!createGameLock){
            createGameLock = true;
            return false;
        }
        return true;
    }
}
