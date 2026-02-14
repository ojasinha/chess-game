package pieces;

import java.awt.image.BufferedImage;

import app.Board;

public class Pawn extends Piece {

    public Pawn(Board board, int col, int row, boolean isWhite) {
        super(board);
        
        // Initialize values.
        this.col = col;
        this.row = row;

        this.xPos = col * board.tileSize;
        this.yPos = row * board.tileSize;

        this.isWhite = isWhite;

        this.name = Piece.PAWN;

        this.value = 1;

        // Get the sprite of the piece from the sprite sheet.
        this.sprite = sheet.getSubimage(5 * sheetScale, isWhite ? 0 : sheetScale, sheetScale, sheetScale).getScaledInstance(board.tileSize, board.tileSize, BufferedImage.SCALE_SMOOTH);

    }
    
    public boolean isValidMovement(int col, int row) {

        int colorIndex = isWhite ? 1 : -1;

        // Push pawn 1.
        if (this.col == col && row == this.row - colorIndex && board.getPiece(col, row) == null) {
            return true;
        }

        // Push pawn 2.
        if (isFirstMove && this.col == col && row == this.row - colorIndex * 2 && board.getPiece(col, row) == null && board.getPiece(col, row + colorIndex) == null) 
            return true;

        // Capture left
        if (col == this.col - 1 && row == this.row - colorIndex && board.getPiece(col, row) != null) {
            return true;
        }

        // Capture right
        if (col == this.col + 1 && row == this.row - colorIndex && board.getPiece(col, row) != null) {
            return true;
        }

        // En Passant left
        if (board.getTileNum(col, row) == board.enPassantTile && col == this.col - 1 && row == this.row - colorIndex && board.getPiece(col, row + colorIndex) != null) {
            return true;
        }

        // En Passant right
        if (board.getTileNum(col, row) == board.enPassantTile && col == this.col + 1 && row == this.row - colorIndex && board.getPiece(col, row + colorIndex) != null) {
            return true;
        }

        return false;
    }
}
