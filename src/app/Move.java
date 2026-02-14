package app;

import pieces.Piece;

public class Move {
    
    // Declare old positions and new positions.
    int oldCol, oldRow;
    int newCol, newRow;

    // Declare the piece and the piece that is captured (if captured).
    Piece piece;
    Piece capture;
    public boolean oldFirstMove;

    // Create the constructor of the Move class.
    public Move(Board board, Piece piece, int newCol, int newRow) {

        this.oldCol = piece.col;
        this.oldRow = piece.row;
        this.newCol = newCol;
        this.newRow = newRow;

        this.piece = piece;
        
        // Get captured piece from the board if there is one.
        this.capture = board.getPiece(newCol, newRow);

    }
}
