package org.mxnik.forcechess.ChessLogic.Pieces;

import org.mxnik.forcechess.ChessLogic.Board.Board;

public class Rook extends Piece {
    public final static int dirCount = 4;
    private static int[] moveSet = new int[(Board.sideLen - 1) * 2];
    static {
        refreshMoveSet();
    }

    static void refreshMoveSet() {
        int size = (Board.sideLen - 1) * 2;
        if (moveSet.length != size) {
            moveSet = new int[size];
        }
    }

    public Rook(boolean color, boolean hasMoved) {
        super(PieceTypes.ROOK, PieceTypes.ROOK, color, hasMoved, PieceMoves.ROOK_GET_MOVES, PieceMoves.ROOK_IS_VALID);
    }

    public Rook(boolean color, boolean hasMoved, PieceMoves.MoveValidator isValidMove, PieceMoves.MoveGenerator getMoves, PieceTypes displayType) {
        super(PieceTypes.ROOK, displayType, color, hasMoved, getMoves, isValidMove);
    }


    @Override
    public int[] getMoveSet() {
        return moveSet;
    }

    @Override
    public int getMaxDir() {
        return dirCount;
    }
}
