package softeng_gc10_My_Shelfie.View.GUI;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;

import javafx.scene.text.Font;
import softeng_gc10_My_Shelfie.Model.CommonGoals.Coordinate;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.Personal;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;
import softeng_gc10_My_Shelfie.Network.ClientController;
import softeng_gc10_My_Shelfie.Network.ClientState;

import java.util.*;

public class GameController {
    //NUM OF PLAYERS PANE
    //@FXML   Button submitButton;
    @FXML   Pane numberPlayers;
    @FXML   ComboBox<Integer> numOfPlayers;

    //LOADING PANE
    @FXML    Pane loadingPane;

    //GAME PANE
    @FXML    Pane gamePane;
    @FXML    GridPane boardGrid;
    @FXML    ImageView endToken;
    @FXML    Pane bottomPane;
        //LEFT
        @FXML    Pane leftPane;
        @FXML    ImageView sharedOne;
        @FXML    ImageView sharedTwo;
        @FXML    ImageView tokenOne;
        @FXML    ImageView tokenTwo;
        //RIGHT
        @FXML    ImageView personalGoal;
        @FXML    Button chatButton;
        @FXML    Button soundButton;
        @FXML    Button exitButton;
        //CENTER
        @FXML    Button pickStop;
        @FXML    Label pickError;
        //BOTTOM
        List<GridPane> shelvesGrid;

    //ORDER PANE
    @FXML    Pane orderPane;
    @FXML    Button confirmOrder;

    //INSERT PANE
    @FXML    Pane insertPane;
    @FXML    GridPane myShelfGrid;


    //GENERAL
    ClientController client;
    SceneController sceneController;
    HashMap<Coordinate,Tile> selectedTiles;
    int assignOrder = 0;
    int[] listIndex;
    int[] tokenI;
    String[] idSelect = {"First","Second","Third"};

    public GameController(){
        this.numOfPlayers = new ComboBox<>();
        sceneController = new SceneController();
        shelvesGrid = new ArrayList<>();
        selectedTiles = new HashMap<>();
    }
    @FXML
    public void initialize() {
        numOfPlayers.getItems().addAll(2,3,4);
    }
    public void setClient(ClientController client){
        this.client = client;
    }

    public void updateBoard(){
        sceneController.changePane(loadingPane,gamePane);
        newBoard();
    }

    public void newBoard(){
        Tile[][] matrix = client.getBoard().getMatrix();
        for(int i=0;i<9;i++) {
            for(int j=0;j<9;j++) {
                if(matrix[i][j] != null && matrix[i][j].isSettable()) {
                    Image image = new Image(matrix[i][j].getImage());
                    ImageView imageView = new ImageView(image);
                    imageView.setFitWidth(54);
                    imageView.setFitHeight(54);
                    int finalI = i, finalJ = j;

                    Platform.runLater(() -> boardGrid.add(imageView, finalJ, finalI));

                    boolean isInvalidCell = matrix[i + 1][j] == null || !matrix[i + 1][j].isSettable()
                            || matrix[i - 1][j] == null || !matrix[i - 1][j].isSettable()
                            || matrix[i][j + 1] == null || !matrix[i][j + 1].isSettable()
                            || matrix[i][j - 1] == null || !matrix[i][j - 1].isSettable();

                    if (isInvalidCell) {
                        imageView.setCursor(Cursor.HAND);
                        imageView.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
                            System.out.println("newBoard: 116");
                            imageView.setOpacity(0.5);
                            System.out.println("newBoard: 118");
                            manageSelection(imageView,matrix, finalI, finalJ);
                            event.consume();
                        });
                    }
                }
            }
        }
    }

    public void reDoBoard(){
        Platform.runLater(() -> boardGrid.getChildren().clear());
        newBoard();
    }

    private void manageSelection(ImageView image,Tile[][] matrix,int x, int y){
        client.setState(ClientState.POP);
        pickError.setText(" ");
        if(!client.isNotMyTurn()) {
            if(selectedTiles.size() == 0) {
                selectedTiles.put(new Coordinate(x, y), matrix[x][y]);

            }
            else if(selectedTiles.size() == 1){
                for(Map.Entry<Coordinate,Tile> tile : selectedTiles.entrySet()){
                    boolean check = (tile.getKey().x() == x && (tile.getKey().y() == y+1 || tile.getKey().y() == y-1)) || ((tile.getKey().x() == x+1 || tile.getKey().x() == x-1) && tile.getKey().y() == y);
                    if(check)
                        selectedTiles.put(new Coordinate(x, y), matrix[x][y]);
                    else{
                        pickError.setText("This tile can't be selected.");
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
                    pickError.setText("This tile can't be selected.");
                    image.setOpacity(1);
                }
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Information");
            alert.setHeaderText("Pick tiles error");
            alert.setContentText("It's not your turn.");
            alert.showAndWait();
        }
    }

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
    }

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
        }
    }

    public void setupMatch() {
        Integer numP;
        do{
            numP = numOfPlayers.getValue();
            if(numP == null)
                System.err.println("Insert a number please");
        }while(numP == null);

        client.setupMatch(numP);
        sceneController.changePane(numberPlayers,loadingPane);
    }
    public Pane getNumberPlayers() {
        return numberPlayers;
    }
    public Pane getLoadingPane() {
        return loadingPane;
    }

    public void showSelectedTiles(){
        pickError.setText(" ");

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
        client.setState(ClientState.POP);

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
    public void fillSelectedTilesPane(Tile[] tiles){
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
                newLabel.setText(String.valueOf(assignOrder));
                newLabel.setStyle("-fx-background-color: white;");
                orderPane.getChildren().add(newLabel);
                imageView.setDisable(true);
                System.out.println(assignOrder + " " + selectedTiles.size());
                if(assignOrder == selectedTiles.size())
                    confirmOrder.setVisible(true);
                event.consume();
            });

            Platform.runLater(() -> orderPane.getChildren().add(imageView));

            i++;
            j++;
        }
    }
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
    public void addPersonalGoals(Personal pGoal) {
        personalGoal.setImage(new Image(pGoal.getFrontImage()));
    }

    public void showChat() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText("Chat communication");
        alert.setContentText("This feature is not ready yet, hold on a little longer.");
        alert.showAndWait();
    }

    public void turnMusic() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText("Music communication");
        alert.setContentText("This feature is not ready yet, hold on a little longer.");
        alert.showAndWait();
    }

    public void disconnect() {
        client.disconnect();
    }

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

    public void insertInShelf(ActionEvent actionEvent) {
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
            client.setState(ClientState.POP);
            System.err.println("Something went wrong.");
        }
        else{
            client.setState(ClientState.READY);
            resetParameters();
            client.endTurn();
        }

        for(GridPane ignored : shelvesGrid) {
            Platform.runLater(() -> ignored.getChildren().clear());
        }

        fillShelf();
        sceneController.removeOverlayScene(insertPane,gamePane);
    }

    private void resetParameters(){
        selectedTiles.clear();
        assignOrder = 0;
        listIndex = null;
    }

    int[] refX= {27,96,165};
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
        addSharedGoals(client.getTokenInGame());
    }

    public void notifyTurn(){
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Player in Turn");
            alert.setHeaderText("Turn");
            alert.setContentText("It's " + client.getCurrentTurn() + "'s turn.");
            alert.showAndWait();
        });

    }
}
