package Controller;

public enum Events {

    INSERT_NUM_PLAYERS,
    INSERT_NICKNAME,    //ASSIGN_ARMCHAIR, ASSIGN_PERSONAL_GOAL, (READY SET GO)
    PICK_TILES,
    //FINISH_PICK,
    //CHOOSE_ORDER_TILES,  //VIEW
    INSERT_TILES //controllo shared(se success, add to list in shared!!!), next turn, fine gioco? //evento enorme
}
