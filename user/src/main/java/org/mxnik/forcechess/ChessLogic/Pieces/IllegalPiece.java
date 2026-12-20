package org.mxnik.forcechess.ChessLogic.Pieces;

public final class IllegalPiece extends Piece {
    public static final IllegalPiece ILLEGAL_PIECE = new IllegalPiece();

    public IllegalPiece() {
        super(PieceTypes.ILLEGAL, PieceTypes.ILLEGAL, true, PieceMoves.ILLEGAL_GET_MOVES, PieceMoves.ILLEGAL_IS_VALID);
    }

    public IllegalPiece(PieceMoves.MoveValidator isValidMove, PieceMoves.MoveGenerator getMoves, PieceTypes displayType) {
        super(PieceTypes.ILLEGAL, displayType, true, getMoves, isValidMove);
    }

    @Override
    int[] getMoveSet() {
        return new int[0];
    }

    @Override
    public int getMaxDir() {
        return 0;
    }
}
