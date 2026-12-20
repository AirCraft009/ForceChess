package org.mxnik.forcechess.ChessLogic.Pieces;

import org.mxnik.forcechess.ChessLogic.Board.Board;
import org.mxnik.forcechess.ChessLogic.Moves.MoveList;

import java.util.Arrays;

import static org.mxnik.forcechess.ChessLogic.Moves.MoveOffsets.*;

public class Pawn extends Piece {
    // can turn into a Queen so this is the max
    public final static int dirCount = 9;
    private static final int[] moveSet = new int[4];
    static final int[] captureMoves = new int[2];
    static {
        refreshMoveSet();
    }

    static void refreshMoveSet() {
        moveSet[0] = UP.offset;
        moveSet[1] = UP.offset * 2;
        moveSet[2] = UP_R.offset;
        moveSet[3] = UP_L.offset;

        captureMoves[0] = UP_R.offset;
        captureMoves[1] = UP_L.offset;
    }

    public Pawn(boolean color, boolean hasMoved) {
        super(PieceTypes.PAWN, PieceTypes.PAWN, color, hasMoved, PieceMoves.PAWN_GET_MOVES, PieceMoves.PAWN_IS_VALID);
    }

    public Pawn(boolean color, boolean hasMoved, PieceMoves.MoveValidator isValidMove, PieceMoves.MoveGenerator getMoves, PieceTypes displayType) {
        super(PieceTypes.PAWN, displayType, color, hasMoved, getMoves, isValidMove);
    }

    @Override
    public int getMovesetLen(){
        // return the amount of moves a queen has (pawn can promote)
        return (Board.sideLen - 1) * 4;
    }

    @Override
    public int getMaxDir() {
        return dirCount;
    }

    @Override
    int[] getMoveSet() {
        return moveSet;
    }

    public static void main(String[] args) {
        Pawn p = new Pawn(true, false);
        Knight k = new Knight(true, false);
        Rook r = new Rook(true, false);
        Bishop b = new Bishop(true, false);
        Piece[] pieces = new Piece[] {p, k, r, b};
        int[] positions = new int[] {8, 28, 36, 36};

        MoveList moveList = new MoveList(pieces.length, 24, 64);

        for (int i = 0; i < pieces.length; i++) {
            pieces[i].getMoves(positions[i], moveList);
        }

        System.out.println(Arrays.toString(moveList.getMovesArray()));
    }

}
