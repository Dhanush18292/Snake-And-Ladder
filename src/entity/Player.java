package entity;

import enums.PLayerSymbol;

public class Player {

    private int playerID;
    private String playerName;
    private PLayerSymbol playerSymbol;

    public Player(int playerID, String playerName, PLayerSymbol playerSymbol) {
        this.playerID = playerID;
        this.playerName = playerName;
        this.playerSymbol = playerSymbol;
    }

    public int getPlayerID() {
        return playerID;
    }

    public void setPlayerID(int playerID) {
        this.playerID = playerID;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public PLayerSymbol getPlayerSymbol() {
        return playerSymbol;
    }

    public void setPlayerSymbol(PLayerSymbol playerSymbol) {
        this.playerSymbol = playerSymbol;
    }
}
