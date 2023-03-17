package Model;

public abstract class Goal {
    private String ID;

    public abstract boolean checkPattern(Shelf check);
}

//aggiunto parametro costruttore per decidere di quale giocatore controllare gli obiettivi