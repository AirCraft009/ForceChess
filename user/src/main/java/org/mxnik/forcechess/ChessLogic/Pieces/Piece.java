package org.mxnik.forcechess.ChessLogic.Pieces;

import org.mxnik.forcechess.ChessLogic.Moves.MoveList;

import java.util.Random;

public abstract class Piece implements Cloneable {
    private static final Random random = new Random();
    // Muss eine Klasse sein IF unterstützt nur Konstanten
    protected final PieceTypes type;
    protected final PieceTypes displayType;
    // mehr als nur schwarz weiß(wie beim board)
    protected final boolean color;
    protected boolean hasMoved;
    protected final PieceMoves.MoveGenerator getMoves;
    protected final PieceMoves.MoveValidator isValidMove;


    public Piece(PieceTypes type, PieceTypes displayType, boolean color, boolean hasMoved, PieceMoves.MoveGenerator getMoves, PieceMoves.MoveValidator isValidMove){
        this.color = color;
        this.type = type;
        this.displayType = displayType;
        this.getMoves = getMoves;
        this.isValidMove = isValidMove;
        setHasMoved(hasMoved);
    }

    public Piece(PieceTypes type, PieceTypes displayType, boolean color, PieceMoves.MoveGenerator getMoves, PieceMoves.MoveValidator isValidMove){
        this.color = color;
        this.type = type;
        this.displayType = displayType;
        this.getMoves = getMoves;
        this.isValidMove = isValidMove;
    }

    public Piece(PieceTypes type, boolean color, boolean hasMoved){
        this(type, type, color, hasMoved, PieceMoves.DEFAULT_GET_MOVES, PieceMoves.FALSE_IS_VALID);
    }

    public Piece(PieceTypes type, boolean color){
        this(type, type, color, PieceMoves.DEFAULT_GET_MOVES, PieceMoves.FALSE_IS_VALID);
    }

    public static Piece createPiece (PieceTypes pieceTypes, PieceTypes displayType, boolean color, boolean hasMoved, PieceMoves.MoveValidator isValidMove, PieceMoves.MoveGenerator getMoves){
        return switch (pieceTypes){
            case PAWN -> new Pawn(color, hasMoved, isValidMove, getMoves, displayType);
            case KNIGHT -> new Knight(color, hasMoved, isValidMove, getMoves, displayType);
            case BISHOP -> new Bishop(color, hasMoved, isValidMove, getMoves, displayType);
            case ROOK -> new Rook(color, hasMoved, isValidMove, getMoves, displayType);
            case QUEEN -> new Queen(color, hasMoved, isValidMove, getMoves, displayType);
            case KING -> new King(color, hasMoved, isValidMove, getMoves, displayType);
            case EMPTY -> throw new IllegalArgumentException("can't create a piece of that type");
            case ILLEGAL -> throw new IllegalArgumentException("can't create a piece of that type");
            default -> throw new IllegalArgumentException("can't create a piece of that type");
        };
    }

    public static Piece createStandardPiece(PieceTypes type, PieceTypes displayType, boolean color, boolean hasMoved) {
        return switch (type) {
            case PAWN -> new Pawn(color, hasMoved, PieceMoves.PAWN_IS_VALID, PieceMoves.PAWN_GET_MOVES, displayType);
            case KNIGHT -> new Knight(color, hasMoved, PieceMoves.KNIGHT_IS_VALID, PieceMoves.KNIGHT_GET_MOVES, displayType);
            case BISHOP -> new Bishop(color, hasMoved, PieceMoves.BISHOP_IS_VALID, PieceMoves.BISHOP_GET_MOVES, displayType);
            case ROOK -> new Rook(color, hasMoved, PieceMoves.ROOK_IS_VALID, PieceMoves.ROOK_GET_MOVES, displayType);
            case QUEEN -> new Queen(color, hasMoved, PieceMoves.QUEEN_IS_VALID, PieceMoves.QUEEN_GET_MOVES, displayType);
            case KING -> new King(color, hasMoved, PieceMoves.KING_IS_VALID, PieceMoves.KING_GET_MOVES, displayType);
            case EMPTY, ILLEGAL, ToPromote -> throw new IllegalArgumentException("can't create a piece of that type");
        };
    }

    public static Piece randMovePiece(Piece p){
        if(p.getType() == PieceTypes.KING)
            return p;
        int choice = random.nextInt(5);
        PieceTypes newType;
        PieceMoves.MoveValidator valid;
        PieceMoves.MoveGenerator gen;

        switch (choice) {
            case 0 -> {
                newType = PieceTypes.PAWN;
                valid = PieceMoves.PAWN_IS_VALID;
                gen = PieceMoves.PAWN_GET_MOVES;
            }
            case 1 -> {
                newType = PieceTypes.KNIGHT;
                valid = PieceMoves.KNIGHT_IS_VALID;
                gen = PieceMoves.KNIGHT_GET_MOVES;
            }
            case 2 -> {
                newType = PieceTypes.BISHOP;
                valid = PieceMoves.BISHOP_IS_VALID;
                gen = PieceMoves.BISHOP_GET_MOVES;
            }
            case 3 -> {
                newType = PieceTypes.ROOK;
                valid = PieceMoves.ROOK_IS_VALID;
                gen = PieceMoves.ROOK_GET_MOVES;
            }
            case 4 -> {
                newType = PieceTypes.QUEEN;
                valid = PieceMoves.QUEEN_IS_VALID;
                gen = PieceMoves.QUEEN_GET_MOVES;
            }
            default -> {
                throw new IllegalStateException("Unexpected value: " + choice);
            }
        }

        return createPiece(newType, p.getDisplayType(), p.getColor(), p.isHasMoved(), valid, gen);
    }

    public boolean getColor() {
        return color;
    }

    public boolean isHasMoved() {
        return hasMoved;
    }

    public void setHasMoved(boolean hasMoved) {
        this.hasMoved = hasMoved;
    }

    public final void getMoves(int pos, MoveList moveList){
        getMoves.getMoves(this, pos, moveList);
    }

    @Override
    public Piece clone() throws CloneNotSupportedException {
        return (Piece) super.clone();
    }


    public final boolean isValidMove(int from, int to){
        return isValidMove.isValidMove(this, from, to);
    }

    abstract int[] getMoveSet();

    public abstract int getMaxDir();

    public int getMovesetLen(){
        return getMoveSet().length;
    }



    public boolean isColor() {
        return color;
    }

    public PieceTypes getType() {
        return type;
    }

    public PieceTypes getDisplayType() {
        return displayType;
    }

    public static void refreshMoveSets() {
        Bishop.refreshMoveSet();
        Rook.refreshMoveSet();
        Queen.refreshMoveSet();
        Knight.refreshMoveSet();
        King.refreshMoveSet();
        Pawn.refreshMoveSet();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Piece{");
        sb.append("type=").append(type);
        sb.append(", color=").append(color);
        sb.append(", hasMoved=").append(hasMoved);
        sb.append('}');
        return sb.toString();
    }
}
