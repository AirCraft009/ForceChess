package org.mxnik.forcechess.ChessLogic.Pieces;

import static org.mxnik.forcechess.ChessLogic.Moves.MoveOffsets.*;

public class Knight extends Piece {
    public final static int dirCount = 8;
    private static final int[] moveSet = new int[dirCount];
    static {
        refreshMoveSet();
    }

    static void refreshMoveSet() {
        moveSet[0] = RIGHT.offset + UP.offset * 2;
        moveSet[1] = LEFT.offset + UP.offset * 2;
        moveSet[2] = RIGHT.offset + DOWN.offset * 2;
        moveSet[3] = LEFT.offset + DOWN.offset * 2;
        moveSet[4] = RIGHT.offset * 2 + UP.offset;
        moveSet[5] = LEFT.offset * 2 + UP.offset;
        moveSet[6] = RIGHT.offset * 2 + DOWN.offset;
        moveSet[7] = LEFT.offset * 2 + DOWN.offset;
    }

    @Override
    public int getMaxDir() {
        return dirCount;
    }

    @Override
    int[] getMoveSet() {
        return moveSet;
    }

    public Knight(boolean color, boolean hasMoved) {
        super(PieceTypes.KNIGHT, PieceTypes.KNIGHT, color, hasMoved, PieceMoves.KNIGHT_GET_MOVES, PieceMoves.KNIGHT_IS_VALID);
    }

    public Knight(boolean color, boolean hasMoved, PieceMoves.MoveValidator isValidMove, PieceMoves.MoveGenerator getMoves, PieceTypes displayType) {
        super(PieceTypes.KNIGHT, displayType, color, hasMoved, getMoves, isValidMove);
    }
}
