package app;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.*;

import pieces.*;

public class Board extends JPanel {
    
    public int tileSize = 65;

    int cols = 8;
    int rows = 8;

    ArrayList<Piece> pieces = new ArrayList<Piece>();

    public Piece selectedPiece;
    
    Input input = new Input(this);
    
    public CheckScanner checkScanner = new CheckScanner(this);

    public int enPassantTile = -1;

    boolean isWhitesTurn;
    
    public long time = System.currentTimeMillis();

    Map<Integer, Character> colMap = new HashMap<>();
    {
        colMap.put(0, 'a');
        colMap.put(1, 'b');
        colMap.put(2, 'c');
        colMap.put(3, 'd');
        colMap.put(4, 'e');
        colMap.put(5, 'f');
        colMap.put(6, 'g');
        colMap.put(7, 'h');
    }

    Map<String, String> pieceMap = new HashMap<>();
    {
        pieceMap.put(Piece.KING, "K");
        pieceMap.put(Piece.QUEEN, "Q");
        pieceMap.put(Piece.BISHOP, "B");
        pieceMap.put(Piece.KNIGHT, "N");
        pieceMap.put(Piece.ROOK, "R");
        pieceMap.put(Piece.PAWN, "");
    }

    public SoundPlayer player = new SoundPlayer();
    
    public Board() {
        // Initiate the board.
        this.setPreferredSize(new Dimension(cols * tileSize, rows * tileSize));

        this.addMouseListener(input);
        this.addMouseMotionListener(input);

        this.isWhitesTurn = true;

        addPieces();
    }

    // Get piece from a certain position on the board
    public Piece getPiece(int col, int row) {

        for (Piece piece : pieces) { // Check each piece on the board.
            if (piece.col == col && piece.row == row) { // Return the piece if it is at the same position.
                return piece;
            }
        }

        // Return null if no piece is found at the position.
        return null;
    }

    // Check if a move is valid.
    public boolean isValidMove(Move move) {

        if (sameTeam(move.piece, move.capture)) {
            return false;
        }

        if (!move.piece.isValidMovement(move.newCol, move.newRow)) {
            return false;
        }

        if (move.piece.moveCollidesWithPiece(move.newCol, move.newRow)) {
            return false;
        }

        if (checkScanner.isKingChecked(move)) {
            return false;
        }

        if (move.piece.isWhite != isWhitesTurn) {
            return false;
        }

        return true;
    }
    
    // Make the move.
    public void makeMove(Move move) {
        String moveString = nameMove(move);
        System.out.println(moveString);

        // Write the move to a file
        try {
            String fileName = "games/moves" + time + ".txt";
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true));
            writer.write(moveString);
            writer.newLine();
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing move to file: " + e.getMessage());
        }

        if (move.piece.name.equals(Piece.PAWN)) {
            movePawn(move);
        } else if (move.piece.name.equals(Piece.KING)) {
            moveKing(move);
        }

        move.piece.col = move.newCol;
        move.piece.row = move.newRow;

        move.piece.xPos = move.newCol * tileSize;
        move.piece.yPos = move.newRow * tileSize;

        move.piece.isFirstMove = false;

        if (move.capture != null) {
            player.playSound("res/capture.wav");
        } else {
            player.playSound("res/move-self.wav");
        }

        capture(move.capture);

        isWhitesTurn = !isWhitesTurn;
    }

    public String nameMove(Move move) {
        String s = "";
        if (move.piece.name.equals(Piece.PAWN)) {
            if (move.capture == null) {
                s = s + colMap.get(move.newCol) + (7 - move.newRow + 1);
            } else {
                s = s + colMap.get(move.piece.col) + "x" + colMap.get(move.newCol) + (7 - move.newRow + 1);
            }
        } else {
            s = pieceMap.get(move.piece.name) + (move.capture != null ? "x" : "") + colMap.get(move.newCol) + (7 - move.newRow + 1);
        }

        return s;
    }

    private void moveKing(Move move) {
        
        if (Math.abs(move.piece.col - move.newCol) == 2) {
            Piece rook;
            if (move.piece.col < move.newCol) {
                rook = getPiece(7, move.piece.row);
                rook.col = 5;
            } else {
                rook = getPiece(0, move.piece.row);
                rook.col = 3;
            }
            rook.xPos = rook.col * tileSize;
        }
        
    }

    private void movePawn(Move move) {
        // En Passant
        int colorIndex = move.piece.isWhite ? 1 : -1;

        if (getTileNum(move.newCol, move.newRow) == enPassantTile) {
            move.capture = getPiece(move.newCol, move.newRow + colorIndex);
        }

        if (Math.abs(move.piece.row - move.newRow) == 2) {
            enPassantTile = getTileNum(move.newCol, move.newRow + colorIndex);
        } else {
            enPassantTile = -1;
        }

        // Promotions
        colorIndex = move.piece.isWhite ? 0 : 7;
        if (move.newRow == colorIndex) {
            promotePawn(move);
        }
    }

    private void promotePawn(Move move) {
        player.playSound("res/promote.wav");
        pieces.add(new Queen(this, move.newCol, move.newRow, move.piece.isWhite));
        capture(move.piece);
    }

    // Capture a piece through move.
    public void capture(Piece piece) {
        pieces.remove(piece);
    }

    // Check if two pieces are on the same team.
    public boolean sameTeam(Piece piece1, Piece piece2) {
        if (piece1 == null || piece2 == null) {
            return false;
        }
        return piece1.isWhite == piece2.isWhite;
    }

    // Get the tile number
    public int getTileNum(int col, int row) {
        return row * rows + col;
    }

    // Find the king
    Piece findKing(boolean isWhite) {
        for (Piece piece : pieces) {
            if (isWhite == piece.isWhite && piece.name.equals(Piece.KING)) {
                return piece;
            }
        }
        return null;
    }

    // Add pieces to the board.
    public void addPieces() {
        // White Pieces
        pieces.add(new King(this, 4, 7, true));
        pieces.add(new Queen(this, 3, 7, true));
        pieces.add(new Bishop(this, 2, 7, true));
        pieces.add(new Bishop(this, 5, 7, true));
        pieces.add(new Knight(this, 1, 7, true));
        pieces.add(new Knight(this, 6, 7, true));
        pieces.add(new Rook(this, 0, 7, true));
        pieces.add(new Rook(this, 7, 7, true));

        pieces.add(new Pawn(this, 0, 6, true));
        pieces.add(new Pawn(this, 1, 6, true));
        pieces.add(new Pawn(this, 2, 6, true));
        pieces.add(new Pawn(this, 3, 6, true));
        pieces.add(new Pawn(this, 4, 6, true));
        pieces.add(new Pawn(this, 5, 6, true));
        pieces.add(new Pawn(this, 6, 6, true));
        pieces.add(new Pawn(this, 7, 6, true));

        // Black Pieces
        pieces.add(new King(this, 4, 0, false));
        pieces.add(new Queen(this, 3, 0, false));
        pieces.add(new Bishop(this, 2, 0, false));
        pieces.add(new Bishop(this, 5, 0, false));
        pieces.add(new Knight(this, 1, 0, false));
        pieces.add(new Knight(this, 6, 0, false));
        pieces.add(new Rook(this, 0, 0, false));
        pieces.add(new Rook(this, 7, 0, false));

        pieces.add(new Pawn(this, 0, 1, false));
        pieces.add(new Pawn(this, 1, 1, false));
        pieces.add(new Pawn(this, 2, 1, false));
        pieces.add(new Pawn(this, 3, 1, false));
        pieces.add(new Pawn(this, 4, 1, false));
        pieces.add(new Pawn(this, 5, 1, false));
        pieces.add(new Pawn(this, 6, 1, false));
        pieces.add(new Pawn(this, 7, 1, false));
    }

    // Paint the board(panel).
    public void paintComponent(Graphics g) {
        // Typecast the Graphics object to a Graphics2D object.
        Graphics2D g2d = (Graphics2D) g;

        // Draw the board.
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < rows; c++) {
                // Set the color of the tile.
                g2d.setColor((c + r) % 2 == 0 ? new Color(227, 198, 181) : new Color(157, 105, 53));

                // Draw the tile at (c * tileSize, r * tileSize) with a width and height of tileSize.
                g2d.fillRect(c * tileSize, r * tileSize, tileSize, tileSize);
            }
        }

        // Draw highlights.
        if (selectedPiece != null) {
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < rows; c++) {
                    if (isValidMove(new Move(this, selectedPiece, c, r))) {
                        g2d.setColor(new Color(252, 232, 81, 150));
                        g2d.fillRect(c * tileSize, r * tileSize, tileSize, tileSize);
                    }
                }
            }
        }

        // Draw check color
        if (checkScanner.isKingChecked(new Move(this, findKing(isWhitesTurn), findKing(isWhitesTurn).col, findKing(isWhitesTurn).row))) {
            player.playSound("res/move-check.wav");
            g2d.setColor(new Color(255, 81, 0, 150));
            g2d.fillRect(findKing(isWhitesTurn).col * tileSize, findKing(isWhitesTurn).row * tileSize, tileSize, tileSize);
        }

        // Draw the pieces.
        for (Piece piece : pieces) {
            piece.paint(g2d);
        }
    }
}
