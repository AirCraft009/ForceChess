package org.mxnik.forcechess.ChessLogic.Pieces;

public final class EmptyPiece extends Piece {
    public static final EmptyPiece EMPTY_PIECE= new EmptyPiece();

    public EmptyPiece() {
        super(PieceTypes.EMPTY, PieceTypes.EMPTY, true, PieceMoves.EMPTY_GET_MOVES, PieceMoves.EMPTY_IS_VALID);
    }

    public EmptyPiece(PieceMoves.MoveValidator isValidMove, PieceMoves.MoveGenerator getMoves, PieceTypes displayType) {
        super(PieceTypes.EMPTY, displayType, true, getMoves, isValidMove);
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

