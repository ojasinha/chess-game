package pieces;

import java.awt.image.BufferedImage;

import app.Board;
import app.Move;

public class King extends Piece {

    public King(Board board, int col, int row, boolean isWhite) {
        super(board);
        
        // Initialize values.
        this.col = col;
        this.row = row;

        this.xPos = col * board.tileSize;
        this.yPos = row * board.tileSize;

        this.isWhite = isWhite;

        this.name = Piece.KING;

        this.value = 10;

        // Get the sprite of the piece from the sprite sheet.
        this.sprite = sheet.getSubimage(0 * sheetScale, isWhite ? 0 : sheetScale, sheetScale, sheetScale).getScaledInstance(board.tileSize, board.tileSize, BufferedImage.SCALE_SMOOTH);

    }
    
    public boolean isValidMovement(int col, int row) {
        return Math.abs((col - this.col) * (row - this.row)) == 1 || Math.abs(col - this.col) + Math.abs(row - this.row) == 1 || canCastle(col, row);
    }

    public boolean canCastle(int col, int row) {

        if (this.row == row) {

            if (col == 6) {
                Piece rook = board.getPiece(7, row);
                if (rook != null && rook.isFirstMove && isFirstMove) {
                    return board.getPiece(5, row) == null &&
                        board.getPiece(6, row) == null &&
                        !board.checkScanner.isKingChecked(new Move(board, this, 5, row));
                }
            } else if (col == 2) {
                Piece rook = board.getPiece(0, row);
                if (rook != null && rook.isFirstMove && isFirstMove) {
                    return board.getPiece(1, row) == null &&
                        board.getPiece(2, row) == null &&
                        board.getPiece(3, row) == null &&
                        !board.checkScanner.isKingChecked(new Move(board, this, 3, row));
                }
            }
        }

        return false;
    }
}
