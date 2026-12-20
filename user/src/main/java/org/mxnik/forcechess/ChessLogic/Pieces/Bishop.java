package org.mxnik.forcechess.ChessLogic.Pieces;

import org.mxnik.forcechess.ChessLogic.Board.Board;

public class Bishop extends Piece {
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

    public Bishop(boolean color, boolean hasMoved) {
        super(PieceTypes.BISHOP, PieceTypes.BISHOP, color, hasMoved, PieceMoves.BISHOP_GET_MOVES, PieceMoves.BISHOP_IS_VALID);
    }

    public Bishop(boolean color, boolean hasMoved, PieceMoves.MoveValidator isValidMove, PieceMoves.MoveGenerator getMoves, PieceTypes displayType) {
        super(PieceTypes.BISHOP, displayType, color, hasMoved, getMoves, isValidMove);
    }


    @Override
    public int getMaxDir() {
        return dirCount;
    }

    @Override
    int[] getMoveSet() {
        return moveSet;
    }
}
