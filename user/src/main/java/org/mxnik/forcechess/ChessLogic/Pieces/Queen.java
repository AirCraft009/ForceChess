package org.mxnik.forcechess.ChessLogic.Pieces;

import org.mxnik.forcechess.ChessLogic.Board.Board;

public class Queen extends Piece {
    public final static int dirCount = 8;
    private static int[] moveSet = new int[(Board.sideLen - 1) * 4];
    static {
        refreshMoveSet();
    }

    static void refreshMoveSet() {
        int size = (Board.sideLen - 1) * 4;
        if (moveSet.length != size) {
            moveSet = new int[size];
        }
    }

    public Queen(boolean color, boolean hasMoved) {
        super(PieceTypes.QUEEN, PieceTypes.QUEEN, color, hasMoved, PieceMoves.QUEEN_GET_MOVES, PieceMoves.QUEEN_IS_VALID);
    }

    public Queen(boolean color, boolean hasMoved, PieceMoves.MoveValidator isValidMove, PieceMoves.MoveGenerator getMoves, PieceTypes displayType) {
        super(PieceTypes.QUEEN, displayType, color, hasMoved, getMoves, isValidMove);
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
