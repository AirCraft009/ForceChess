package org.mxnik.forcechess.ChessLogic.Pieces;

import static org.mxnik.forcechess.ChessLogic.Moves.MoveOffsets.*;

public class King extends Piece {
    public static final int dirCount = 10;
    private static final int[] moveSet = new int[dirCount];
    static {
        refreshMoveSet();
    }

    static void refreshMoveSet() {
        moveSet[0] = UP.offset;
        moveSet[1] = RIGHT.offset;
        moveSet[2] = DOWN.offset;
        moveSet[3] = LEFT.offset;
        moveSet[4] = UP_R.offset;
        moveSet[5] = UP_L.offset;
        moveSet[6] = DOWN_R.offset;
        moveSet[7] = DOWN_L.offset;
        moveSet[8] = RIGHT.offset * 2;
        moveSet[9] = LEFT.offset * 2;
    }

    @Override
    public int getMaxDir() {
        return dirCount;
    }

    public King(boolean color, boolean hasMoved) {
        super(PieceTypes.KING, PieceTypes.KING, color, hasMoved, PieceMoves.KING_GET_MOVES, PieceMoves.KING_IS_VALID);
    }

    public King(boolean color, boolean hasMoved, PieceMoves.MoveValidator isValidMove, PieceMoves.MoveGenerator getMoves, PieceTypes displayType) {
        super(PieceTypes.KING, displayType, color, hasMoved, getMoves, isValidMove);
    }

    @Override
    int[] getMoveSet() {
        return moveSet;
    }
}
