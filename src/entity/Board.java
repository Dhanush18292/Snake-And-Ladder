package entity;

import enums.CellState;

public class Board {

    private Cell[][] board;
    private int size;

    public Board(int size) {
        this.size = size;
        board = new Cell[size][size];



        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {

                board[i][j] = new Cell(i, j);
            }

        }
    }

    public void displayBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j].getCellState() == CellState.EMPTY) {
                    System.out.print("- ");
                }else{
                    System.out.print(board[i][j].getPlayer().getPlayerSymbol()+ " ");
                }
            }
            System.out.println();
        }
    }


}
