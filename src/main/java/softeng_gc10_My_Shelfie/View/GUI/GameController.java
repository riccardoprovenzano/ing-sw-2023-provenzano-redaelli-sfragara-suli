package softeng_gc10_My_Shelfie.View.GUI;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;

import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import softeng_gc10_My_Shelfie.Model.Coordinate;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.Personal;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;
import softeng_gc10_My_Shelfie.Network.ClientController;
import softeng_gc10_My_Shelfie.Network.ClientState;

import java.util.*;

public class GameController {
    //NUM OF PLAYERS PANE
    @FXML   Pane numberPlayers;
    @FXML   ComboBox<Integer> numOfPlayers;
    @FXML   Label errorLabel;

    //LOADING PANE
    @FXML    Pane loadingPane;

    //GAME PANE
    @FXML    Pane gamePane;
    @FXML    GridPane boardGrid;
    @FXML    ImageView endToken;
    @FXML    Pane bottomPane;
    @FXML    Circle notification;
        //LEFT
        @FXML    Pane leftPane;
        @FXML    ImageView sharedOne;
        @FXML    ImageView sharedTwo;
        @FXML    ImageView tokenOne;
        @FXML    ImageView tokenTwo;
        //RIGHT
        @FXML    ImageView personalGoal;
        @FXML    Button chatButton;
        @FXML    Button exitButton;
        //CENTER
        @FXML    Button pickStop;
        @FXML    Label turnLabel;
        @FXML    ComboBox<String> sendTo;
        //BOTTOM
        @FXML    AnchorPane chatPane;
        @FXML    TextArea chatContent;
        @FXML    TextArea msgToSend;
        List<GridPane> shelvesGrid;

    //ORDER PANE
    @FXML    Pane orderPane;
    @FXML    Button confirmOrder;

    //INSERT PANE
    @FXML    Pane insertPane;
    @FXML    GridPane myShelfGrid;

    //END PANE
    @FXML    Pane endPane;
    @FXML    Label winLabel;
    @FXML    Label loseLabel;
    @FXML    Label leaderBoardLabel;

    //GENERAL
    ClientController client;
    SceneController sceneController;
    HashMap<Coordinate,Tile> selectedTiles;
    int assignOrder = 0;
    int[] refX= {27,96};
    int[] listIndex;
    int[] tokenI;
    String[] idSelect = {"First","Second","Third"};
    boolean errorFlag;

    /**
     * Constructor GameController creates a new GameController instance.
     */
    public GameController(){
        this.numOfPlayers = new ComboBox<>();
        sceneController = new SceneController();
        shelvesGrid = new ArrayList<>();
        selectedTiles = new HashMap<>();
        errorFlag = false;
    }
    /**
     * Initialize comboBoxes with default options
     */
    @FXML
    public void initialize() {
        numOfPlayers.getItems().addAll(2,3,4);
        sendTo.getItems().addAll("Everyone");
        sendTo.setValue("Everyone");
    }
    /**
     * Sets client
     * @param client client controller to set
     */
    public void setClient(ClientController client){
        this.client = client;
    }

    /**
     *  Setups the match with the number of player obtained by client input
     */
    public void setupMatch() {
        Integer numP;
        numP = numOfPlayers.getValue();
        if(numP == null) {
            errorLabel.setText("Insert a number please");
            errorLabel.setVisible(true);
            return;
        }
        client.setupMatch(numP);
        sceneController.changePane(numberPlayers,loadingPane);
    }

    //EXCEPTION
    /**
     * Displays through alert the error that was made to all the players
     * @param error error that was made
     * @param nickError player's nickname who did the error
     */
    public void showException(String error, String nickError){
        errorFlag = true;
        if(nickError.equals(client.getNickname())){
            showAlert(error,Alert.AlertType.WARNING);
            newBoard();
            selectedTiles.clear();
        }else
            showAlert(nickError + " made a mistake.",Alert.AlertType.WARNING);
    }

    /**
     * Launches an alert containing messageError
     * @param messageError text to show in the alert
     */
    public void showAlert(String messageError, Alert.AlertType alertType){
        Platform.runLater(()->{
            Alert alert = new Alert(alertType);
            alert.setTitle("Warning");
            alert.setHeaderText(messageError);
            alert.showAndWait();
        });
    }

    //BOARD
    /**
     * Changes pane from loading pane to game pane and fills the board grid
     */
    public void updateBoard(){
        sceneController.changePane(loadingPane,gamePane);
        newBoard();
    }
    /**
     *
     * Clears and refills boardGrid
     */
    public void reDoBoard(){
        Platform.runLater(() -> boardGrid.getChildren().clear());
        newBoard();
    }

    /**
     * Fills the board grid and adds a click event to selectable tiles
     */
    public void newBoard(){
        Tile[][] matrix = client.getBoard().getMatrix();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (matrix[i][j] != null && matrix[i][j].isSettable()) {
                    Image image = new Image(matrix[i][j].getImage());
                    ImageView imageView = new ImageView(image);
                    imageView.setFitWidth(54);
                    imageView.setFitHeight(54);
                    int finalI = i, finalJ = j;

                    Platform.runLater(() -> boardGrid.add(imageView, finalJ, finalI));

                    boolean isInvalidCell = (i < 8 && matrix[i + 1][j] == null) || (i < 8 && !matrix[i + 1][j].isSettable())
                            || (i > 0 && matrix[i - 1][j] == null) || (i > 0 && !matrix[i - 1][j].isSettable())
                            || (j < 8 && matrix[i][j + 1] == null) || (j < 8 && !matrix[i][j + 1].isSettable())
                            || (j > 0 && matrix[i][j - 1] == null) || (j > 0 && !matrix[i][j - 1].isSettable());

                    if (isInvalidCell) {
                        imageView.setCursor(Cursor.HAND);
                        imageView.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
                            if(!client.isNotMyTurn()) {
                                if (imageView.getOpacity() == 0.5) {
                                    if(selectedTiles.size()==1)
                                        pickStop.setDisable(true);
                                    selectedTiles.remove(new Coordinate(finalI, finalJ));
                                    imageView.setOpacity(1);
                                } else {
                                    if(selectedTiles.size() == 0)
                                        pickStop.setDisable(false);
                                    imageView.setOpacity(0.5);
                                    manageSelection(imageView, matrix, finalI, finalJ);
                                }
                            } else {
                                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                                alert.setTitle("Information");
                                alert.setHeaderText("Pick tiles error");
                                alert.setContentText("It's not your turn.");
                                alert.showAndWait();
                            }
                            event.consume();

                        });
                    }
                }
            }
        }
        if (client.getBoard().getEndPoint() == null) {
            endToken.setVisible(false);
        }
    }

    //SHELF METHODS
    /**
     * Creates the shelves and their grid for each player
     * @param numP number of players in the match
     */
    public void createShelves(int numP){
        int dim=300,dx;
        if(numP != 0)
            dim = 1536 / numP;
        dx = (dim-300)/2;

        for(int i=0;i<numP;i++){
            int x=i*dim + dx;
            Image image = new Image("Elements/boards/bookshelf.png");
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(300);
            imageView.setFitHeight(300);
            imageView.setX(x);
            imageView.setY(0);
            String nickname = client.getShelf().get(i).getNickname();
            GridPane shelfGrid = sceneController.createGridPane(20,x+32,240,nickname);
            Platform.runLater(() -> {
                bottomPane.getChildren().add(shelfGrid);
                bottomPane.getChildren().add(imageView);
            });
            shelvesGrid.add(shelfGrid);
            Label nicknameShelf = new Label(nickname);
            nicknameShelf.setLayoutX(x + ((double) (300 - nickname.length()) /2));
            nicknameShelf.setLayoutY(0);
            nicknameShelf.setStyle("-fx-background-color: white;");
            nicknameShelf.setFont(new Font(nicknameShelf.getFont().getName(), 15));
            Platform.runLater(() -> bottomPane.getChildren().add(nicknameShelf));
        }
        tokenI = new int[client.getShelf().size()];
        addCouch();

        for(ShelfView s: client.getShelf()){
            if(!s.getNickname().equals(client.getNickname()))
                sendTo.getItems().add(s.getNickname());
        }
    }

    /**
     * Updates all players' shelves and show the end token near the shelf if player achieved it
     */
    public void fillShelf(){
        for(GridPane shelf : shelvesGrid){
            ShelfView shelfView = null;
            for(ShelfView s : client.getShelf()){
                if(s.getNickname().equals(shelf.getId())) {
                    shelfView = s;
                    break;
                }
            }
            assert shelfView != null;
            Tile[][] matrix = shelfView.getGrill();

            for(int i=0; i<6; i++){
                for(int j=0; j<5; j++){
                    if(matrix[i][j] != null) {
                        Image image = new Image(matrix[i][j].getImage());
                        ImageView imageView = new ImageView(image);
                        imageView.setFitWidth(42);
                        imageView.setFitHeight(42);
                        int finalI = i, finalJ = j;
                        Platform.runLater(() -> shelf.add(imageView, finalJ, finalI));
                    }
                }
            }
            if(shelfView.getEndPoint()!=null){
                Image imageToken = new Image(shelfView.getEndPoint().getImage());
                ImageView imageViewToken = new ImageView(imageToken);
                imageViewToken.setFitHeight(40);
                imageViewToken.setFitWidth(40);
                imageViewToken.setY(273);
                imageViewToken.setX(shelf.getLayoutX() + 165);
                Platform.runLater(() -> bottomPane.getChildren().add(imageViewToken));
            }
        }

    }

    /**
     * Adds the couch's image to the first player's visual shelf
     */
    private void addCouch(){
        for(ShelfView s : client.getShelf()){
            if(s.isFirst()){
                Image image = new Image("Elements/misc/firstplayertoken.png");
                ImageView imageView = new ImageView(image);
                imageView.setFitWidth(60);
                imageView.setFitHeight(60);
                double x = 0;
                for(GridPane gp : shelvesGrid){
                    if(gp.getId().equals(s.getNickname()))
                        x = gp.getLayoutX();
                }

                imageView.setX(x+233);
                imageView.setY(240);
                Platform.runLater(() -> bottomPane.getChildren().add(imageView));
                break;
            }
        }
    }

    //SCENE METHODS
    /**
     * Returns pane showed to first player to choose number of player
     * @return numberPlayers pane
     */
    public Pane getNumberPlayers() {
        return numberPlayers;
    }
    /**
     * Returns pane showed to players waiting for the game start
     * @return loadingPane pane
     */
    public Pane getLoadingPane() {
        return loadingPane;
    }


    //SELECTION AND INSERTION METHODS
    /**
     * Manages the selected tiles checking the validity of its coordinates and checks if it's client's turn
     * @param image imageView that was clicked
     * @param matrix matrix that represents board
     * @param x row of the selected tile
     * @param y column of the selected tile
     */
    private void manageSelection(ImageView image,Tile[][] matrix,int x, int y){
            if(selectedTiles.size() == 0) {
                selectedTiles.put(new Coordinate(x, y), matrix[x][y]);

            }
            else if(selectedTiles.size() == 1){
                for(Map.Entry<Coordinate,Tile> tile : selectedTiles.entrySet()){
                    boolean check = (tile.getKey().x() == x && (tile.getKey().y() == y+1 || tile.getKey().y() == y-1)) || ((tile.getKey().x() == x+1 || tile.getKey().x() == x-1) && tile.getKey().y() == y);
                    if(check)
                        selectedTiles.put(new Coordinate(x, y), matrix[x][y]);
                    else{
                        showAlert("This tile can't be selected.",Alert.AlertType.WARNING);
                        image.setOpacity(1);
                    }
                }
            } else if (selectedTiles.size() == 2) {
                Coordinate[] coords = new Coordinate[2];
                int i=0;
                for(Map.Entry<Coordinate,Tile> tile : selectedTiles.entrySet()){
                    coords[i] = tile.getKey();
                    i++;
                }
                boolean check = (coords[0].x() == coords[1].x() && coords[1].x() == x && (coords[0].y() == y+1 || coords[0].y() == y-1 || coords[1].y() == y+1 || coords[1].y() == y-1)) || (coords[0].y() == coords[1].y() && coords[1].y() == y && (coords[0].x() == x+1 || coords[0].x() == x-1 || coords[1].x() == x+1 || coords[1].x() == x-1));
                if(check)
                    selectedTiles.put(new Coordinate(x,y),matrix[x][y]);
                else{
                    showAlert("This tile can't be selected.",Alert.AlertType.WARNING);
                    image.setOpacity(1);
                }
            }

    }
    /**
     * Builds the right parameters for the method that pops the tiles from the board
     */
    public void showSelectedTiles(){
        int dim = selectedTiles.size();
        int xCoord = -1, yCoord = -1;
        boolean flagX = true, flagY = true;

        for (Map.Entry<Coordinate, Tile> entry : selectedTiles.entrySet()) {
            Coordinate coordinate = entry.getKey();
            if (xCoord == -1)
                xCoord = coordinate.x();
            else if (xCoord != coordinate.x()) {
                flagX = false;
                xCoord = Math.min(xCoord,coordinate.x());
            }
            if (yCoord == -1)
                yCoord = coordinate.y();
            else if (yCoord != coordinate.y()) {
                flagY = false;
                yCoord = Math.min(yCoord,coordinate.y());
            }
        }

        char dir = ' ';

        if(dim == 1){
            client.pickTiles(xCoord,yCoord,'S',1);
            return;
        }
        if (flagX && !flagY)
            dir = 'E';
        else if (!flagX && flagY)
            dir = 'S';

        client.pickTiles(xCoord,yCoord,dir,dim);
    }
    /**
     * Switches from game pane to order pane and adds click event to tiles aimed to decide the insertion order
     * @param tiles selected tiles
     */
    public void fillSelectedTilesPane(Tile[] tiles){
        pickStop.setDisable(true);
        sceneController.addOverlayScene(gamePane,orderPane);

        int[] x = null;
        if(tiles.length == 2)
            x = new int[]{588, 795};
        else if (tiles.length == 3)
            x = new int[]{483, 693, 903};
        else if(tiles.length == 1)
            x = new int[]{693};

        int i=0, j=0;
        for(Tile t : tiles){
                assert x != null;
            Image image = new Image(t.getImage());
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(150);
            imageView.setFitHeight(150);
            imageView.setX(x[i]);
            imageView.setY(46);
            Label newLabel = new Label();

            newLabel.setLayoutX(imageView.getX()+75);
            newLabel.setLayoutY(imageView.getY()+75);
            newLabel.setId(idSelect[j]);

            imageView.setCursor(Cursor.HAND);
            imageView.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
                assignOrder++;
                Font font = new Font("Times New Roman", 30);
                newLabel.setText(String.valueOf(assignOrder));
                newLabel.setFont(font);
                DropShadow dropShadow = new DropShadow();
                dropShadow.setColor(javafx.scene.paint.Color.WHITE);
                dropShadow.setRadius(15);
                dropShadow.setSpread(1);
                newLabel.setEffect(dropShadow);

                orderPane.getChildren().add(newLabel);
                imageView.setDisable(true);
                if(assignOrder == selectedTiles.size())
                    confirmOrder.setVisible(true);
                event.consume();
            });

            Platform.runLater(() -> orderPane.getChildren().add(imageView));

            i++;
            j++;
        }
    }

    /**
     * Obtains insertion order from event and prepares client's shelf to switch to insertPane where
     * the insertion column will be chosen
     * @param actionEvent event necessary to get the number on the tile clicked
     */
    public void buildOrder(ActionEvent actionEvent) {
        confirmOrder.setVisible(false);
        listIndex = new int[selectedTiles.size()];
        Scene scene = ((Node) actionEvent.getSource()).getScene();
        int k = 0;
        for (String s : idSelect) {
            Node node = scene.lookup("#" + s);
            if (node instanceof Label label) {
                String labelText = label.getText();
                listIndex[k] = Integer.parseInt(labelText);
            }
            k++;
        }
        orderPane.getChildren().removeIf(node -> node instanceof ImageView);
        orderPane.getChildren().removeIf(node -> node instanceof Label);

        Tile[][] matrix = client.getShelf().get(0).getGrill();
        for(int i=0;i<6;i++){
            for(int j=0;j<5;j++){
                if(matrix[i][j] != null) {
                    Image image = new Image(matrix[i][j].getImage());
                    ImageView imageView = new ImageView(image);
                    imageView.setFitWidth(70);
                    imageView.setFitHeight(70);
                    int finalI = i, finalJ = j;
                    Platform.runLater(() -> myShelfGrid.add(imageView, finalJ, finalI));
                }
            }
        }
        sceneController.changePane(orderPane,insertPane);
    }

    /**
     * Manages the insertion tiles' event, in case of no exceptions changes definitely from insert pane to game pane
     * otherwise goes back to insertPane
     * @param actionEvent selection column's event
     */
    public void insertInShelf(ActionEvent actionEvent) {
        errorFlag = false;
        client.setState(ClientState.READY);
        Object source = actionEvent.getSource();
        String id = null;
        if (source instanceof Node node)
            id = node.getId();
        int column;
        switch(Objects.requireNonNull(id)) {
            case "One" -> column = 0;
            case "Two" -> column = 1;
            case "Three" -> column = 2;
            case "Four" -> column = 3;
            case "Five" -> column = 4;
            default -> column = -1;
        }

        if(!client.selectedOrder(column, listIndex)){
            System.err.println("Something went wrong.");
        } else {
            for (GridPane ignored : shelvesGrid) {
                Platform.runLater(() -> ignored.getChildren().clear());
            }
            fillShelf();
            sceneController.removeOverlayScene(insertPane, gamePane);
            if(errorFlag)
                sceneController.addOverlayScene(gamePane,insertPane);
            resetParameters();
        }
    }


    //COMMON GOALS METHODS
    /**
     * Fills and updates the section dedicated to the common goals with its image and the first token achievable
     * @param tokenInGame contains the common goal's name and its achievable token
     */
    public void addSharedGoals(HashMap<String[], Token> tokenInGame) {
        String[] pathShared = new String[2], pathToken = new String[2];
        int i = 0;
        for (Map.Entry<String[], Token> token : tokenInGame.entrySet()) {
            pathShared[i] = token.getKey()[8].substring(1, token.getKey()[8].length() - 1);
            pathShared[i] = pathShared[i].replaceAll("\\s", "");
            pathShared[i] = "Elements/common goal cards/" + pathShared[i].toLowerCase() + ".jpg";
            if(token.getValue() != null)
                pathToken[i] = token.getValue().getImage();
            else
                pathShared[i] = "Elements/common goal cards/back.jpg";
            i++;
        }
        sharedOne.setImage(new Image(pathShared[0]));
        if(!pathShared[0].equals("Elements/common goal cards/back.jpg"))
            tokenOne.setImage(new Image(pathToken[0]));
        else
            tokenOne.setVisible(false);
        sharedTwo.setImage(new Image(pathShared[1]));
        if(!pathShared[1].equals("Elements/common goal cards/back.jpg"))
            tokenTwo.setImage(new Image(pathToken[1]));
        else
            tokenTwo.setVisible(false);
    }

    /**
     *Adds the image of personal goal in the scene
     * @param pGoal personal goal to show
     */
    public void addPersonalGoals(Personal pGoal) {
        personalGoal.setImage(new Image(pGoal.getFrontImage()));
    }

    /**
     * Updates token below the shelf and adds shared goals obtained by player
     * @param t new token to show
     * @param nickname player's nickname achieved a new token
     */
    public void updateToken(Token t, String nickname) {
        int i=0;
        for(GridPane shelf : shelvesGrid){
            if(nickname.equals(shelf.getId())){
                Image imageToken = new Image(t.getImage());
                ImageView imageViewToken = new ImageView(imageToken);
                imageViewToken.setFitHeight(40);
                imageViewToken.setFitWidth(40);
                imageViewToken.setY(273);
                imageViewToken.setX(shelf.getLayoutX() + refX[tokenI[i]]);
                Platform.runLater(() -> bottomPane.getChildren().add(imageViewToken));
                tokenI[i]++;
                break;
            }
            i++;
        }
        if(!t.getTokenType().equals("endPoint"))
            addSharedGoals(client.getTokenInGame());
    }


    //CHAT METHODS
    /**
     * Called on chat button click and displays the content of the chat
     */
    @FXML
    public void requestChat() {
        notification.setVisible(false);

        if(!chatPane.isVisible() && chatPane.isDisable()) {
            client.showChat();
            chatPane.setVisible(true);
            chatPane.setDisable(false);
        } else {
            chatPane.setDisable(true);
            chatPane.setVisible(false);
            chatContent.setText(null);
        }
    }
    /**
     * Shows chat to player
     * @param chat chat to show
     */
    public void showChat(String chat){
        Platform.runLater(() -> chatContent.setText(chat));
    }

    /**
     * Called on button click, sends the message obtained through text area
     */
    @FXML
    public void sendMessage() {
        String msg = msgToSend.getText();
        String msgTo = sendTo.getValue();
        if(msgTo.equals("Everyone"))
            //null if the message is to be sent to everyone, otherwise nickname
            client.sendChatMessage(msg, null);
        else
            client.sendChatMessage(msg, msgTo);
        msgToSend.setText(null);
        client.showChat();
    }
    /**
     * Notifies new message sent to client
     * Changes chat button's color to green if chat is close
     * otherwise shows the updated chat
     */
    public void receiveNewMessage(){
        if(!chatPane.isVisible())
            notification.setVisible(true);
        else
            client.showChat();
    }

    /**
     * Handles the enter key event to send a new message
     * @param keyEvent key event received from GUI
     */
    public void handleKeyPressed(KeyEvent keyEvent) {
        if(keyEvent.getCode().getName().equals("Enter")){
            String msg = msgToSend.getText();
            String msgTo = sendTo.getValue();
            if(msgTo.equals("Everyone"))
                //null if it has to be sent to everyone
                client.sendChatMessage(msg, null);
            else
                client.sendChatMessage(msg, msgTo);
            msgToSend.setText(null);
            client.showChat();
        }
    }


    //TURN METHODS
    /**
     * Resets the parameters preparing the client for the next turn
     */
    private void resetParameters(){
        selectedTiles.clear();
        assignOrder = 0;
        if(!errorFlag)
            listIndex = null;
    }

    /**
     * Changes label content when the turn changes
     */
    public void notifyTurn(){
        Platform.runLater(() -> {
            turnLabel.setText("Player in turn: " + client.getCurrentTurn());
            turnLabel.setLayoutX((536-turnLabel.getWidth())/2);
        });
    }

    //END GAME
    /**
     * Checks the first place in order to choose if the client won or lost
     * @param classification contains players' nicknames and points they have achieved
     */
    public void endGame(LinkedHashMap<String,Integer> classification) {
        sceneController.changePane(gamePane,endPane);
        Map.Entry<String, Integer> firstPlace = classification.entrySet().iterator().next();
        if(firstPlace.getKey().equals(client.getNickname())){
            sceneController.changeLabel(loseLabel,winLabel);
        }
        buildLeaderboard(classification);
    }
    /**
     * Builds leaderboard to show at the game's ending
     * @param classification contains players' nicknames and points they have achieved
     */
    private void buildLeaderboard(LinkedHashMap<String,Integer> classification){
        StringBuilder labelContent = new StringBuilder();
        int i = 0;
        for (Map.Entry<String, Integer> entry : classification.entrySet()) {
            String key = entry.getKey();
            int value = entry.getValue();
            i++;
            labelContent.append(String.format("%n%d° : %s   %d points", i, key.toUpperCase(), value));
        }
        labelContent.append("\n");
        Platform.runLater(() -> leaderBoardLabel.setText(labelContent.toString()));
        leaderBoardLabel.setAlignment(Pos.CENTER);
    }

    /**
     * Disconnects client on button click
     */
    public void disconnect() {
        client.disconnect();
    }
}
