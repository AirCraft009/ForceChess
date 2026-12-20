package org.mxnik.forcechess.ChessLogic.Pieces;

public enum PieceTypes {
    PAWN(1),
    KNIGHT(3),
    BISHOP(3),
    ROOK(5),
    QUEEN(9),
    KING(Integer.MAX_VALUE),
    ToPromote(0),
    EMPTY(0),
    ILLEGAL(-1);


    public final int value;
    PieceTypes(int val){
        this.value = val;
    }

    public static PieceTypes toPiece(int value){
        return switch (value){
            case 1 -> PAWN;
            case 2 -> KNIGHT;
            case 3 -> BISHOP;
            case 4 -> ROOK;
            case 5 -> QUEEN;
            case 6 -> KING;
            default -> throw new IllegalStateException("Unexpected value: " + value);
        };
    }

}


