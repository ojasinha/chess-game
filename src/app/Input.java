package app;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import pieces.Piece;

public class Input extends MouseAdapter {

    Board board;

    // Initiate the input.
    public Input(Board board) {
        this.board = board;
    }

    // Peform the following if mouse is dragged.
    @Override
    public void mouseDragged(MouseEvent e) {
        if (board.selectedPiece != null) { // If a piece is selected.

            board.selectedPiece.xPos = e.getX() - board.tileSize / 2;
            board.selectedPiece.yPos = e.getY() - board.tileSize / 2;
            // Subtract half of the tile size to center the piece on the mouse.

            // Repaint the board.
            board.repaint();
        }
    }

    // Perform the following is mouse is pressed.
    @Override
    public void mousePressed(MouseEvent e) {

        // Get the coordinates of the mouse cursor.
        int col = e.getX() / board.tileSize;
        int row = e.getY() / board.tileSize;

        // Get the piece at that coordinate/tile.
        Piece pieceXY = board.getPiece(col, row);
        if (pieceXY != null) {
            board.selectedPiece = pieceXY;
        }

    }

    // Perform the following if mouse is released.
    @Override
    public void mouseReleased(MouseEvent e) {

        // Get the coordinates of the mouse cursor.
        int col = e.getX() / board.tileSize;
        int row = e.getY() / board.tileSize;

        if (board.selectedPiece != null) { // If a piece is selected.

            Move move = new Move(board, board.selectedPiece, col, row); // Create a move object.

            if (board.isValidMove(move)) { // Make a move if move is valid.
                board.makeMove(move);
            } else { // Otherwise, return the piece to its original position.
                board.selectedPiece.xPos = board.selectedPiece.col * board.tileSize;
                board.selectedPiece.yPos = board.selectedPiece.row * board.tileSize;
            }

        }

        // Deselect the piece.
        board.selectedPiece = null;

        // Repaint the board.
        board.repaint();

    }
    
}
