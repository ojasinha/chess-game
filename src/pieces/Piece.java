package pieces;

import javax.imageio.ImageIO;

import app.Board;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

// This is an abstract base class for a chess piece.
// Every piece on the chess board extends this class.
public abstract class Piece {
    
    // The column and row number of the piece on the board.
    public int col, row;

    // The x and y positions of the piece on the frame.
    public int xPos, yPos;

    // Whether the piece is white.
    public boolean isWhite;

    // Name of the piece.
    public String name;

    // The value of the piece.
    public int value;

    public boolean isFirstMove = true;

    // Create a string constant for easier access to piece names
    public static final String KING = "King";
    public static final String QUEEN = "Queen";
    public static final String ROOK = "Rook";
    public static final String BISHOP = "Bishop";
    public static final String KNIGHT = "Knight";
    public static final String PAWN = "Pawn";

    // The sprite sheet containing sprites of all the pieces.
    BufferedImage sheet;
    {
        // Load the sprite sheet.
        try {
            sheet = ImageIO.read(ClassLoader.getSystemResourceAsStream("res/pieces.png"));
        } catch (IOException e) {
            e.printStackTrace(); // Print stack trace if the sprite sheet is not found.
        }
    }
    protected int sheetScale = sheet.getWidth() / 6; // The scale of the sprite sheet.

    // The actual sprite of the piece.
    Image sprite;

    // The board on which the piece exists.
    Board board;

    // The constructor of the Piece class.
    public Piece(Board board) {
        // Initialize the board.
        this.board = board;
    }

    public boolean isValidMovement(int col, int row) {
        return true;
    }

    public boolean moveCollidesWithPiece(int col, int row) {
        return false;
    }

    // Paint the piece
    public void paint(Graphics2D g2d) {
        g2d.drawImage(sprite, xPos, yPos, null); // Draw the sprite of the piece.
    }
}