package org.mxnik.forcechess.ChessLogic.Pieces;

import org.mxnik.forcechess.ChessLogic.Board.Board;
import org.mxnik.forcechess.ChessLogic.Moves.MoveList;

import static org.mxnik.forcechess.ChessLogic.Board.BoardHelper.*;
import static org.mxnik.forcechess.ChessLogic.Moves.MoveOffsets.*;

public class PieceMoves {

    @FunctionalInterface
    public interface MoveGenerator {
        void getMoves(Piece piece, int pos, MoveList moveList);
    }

    @FunctionalInterface
    public interface MoveValidator {
        boolean isValidMove(Piece piece, int from, int to);
    }

    public static final MoveGenerator DEFAULT_GET_MOVES = PieceMoves::defaultGetMoves;
    public static final MoveValidator FALSE_IS_VALID = (piece, from, to) -> false;

    public static final MoveGenerator PAWN_GET_MOVES = PieceMoves::pawnGetMoves;
    public static final MoveValidator PAWN_IS_VALID = PieceMoves::pawnIsValidMove;

    public static final MoveGenerator ROOK_GET_MOVES = PieceMoves::rookGetMoves;
    public static final MoveValidator ROOK_IS_VALID = PieceMoves::rookIsValidMove;

    public static final MoveGenerator KNIGHT_GET_MOVES = DEFAULT_GET_MOVES;
    public static final MoveValidator KNIGHT_IS_VALID = PieceMoves::knightIsValidMove;

    public static final MoveGenerator BISHOP_GET_MOVES = PieceMoves::bishopGetMoves;
    public static final MoveValidator BISHOP_IS_VALID = PieceMoves::bishopIsValidMove;

    public static final MoveGenerator QUEEN_GET_MOVES = PieceMoves::queenGetMoves;
    public static final MoveValidator QUEEN_IS_VALID = PieceMoves::queenIsValidMove;

    public static final MoveGenerator KING_GET_MOVES = PieceMoves::kingGetMoves;
    public static final MoveValidator KING_IS_VALID = PieceMoves::kingIsValidMove;

    public static final MoveGenerator EMPTY_GET_MOVES = DEFAULT_GET_MOVES;
    public static final MoveValidator EMPTY_IS_VALID = FALSE_IS_VALID;

    public static final MoveGenerator ILLEGAL_GET_MOVES = DEFAULT_GET_MOVES;
    public static final MoveValidator ILLEGAL_IS_VALID = FALSE_IS_VALID;

    public static void defaultGetMoves(Piece piece, int pos, MoveList moveList) {
        moveList.startPiece();
        int[] mSet = piece.getMoveSet();

        for (int moveOffset : mSet) {
            int target = pos + moveOffset * ((piece.color) ? 1 : -1);
            if (!piece.isValidMove(pos, target)) {
                continue;
            }

            moveList.startDirection();
            moveList.addMove(target);
        }
    }

    public static void pawnGetMoves(Piece piece, int pos, MoveList moveList) {
        moveList.startPiece();

        moveList.startDirection();
        int target = pos + UP.offset * ((piece.color) ? 1 : -1);
        if (piece.isValidMove(pos, target)) {
            moveList.addMoves(target);
        }

        target = pos + UP.offset * 2 * ((piece.color) ? 1 : -1);
        if (!piece.hasMoved && getRow(pos) == (piece.color ? 1 : Board.sideLen - 2) && piece.isValidMove(pos, target)) {
            moveList.addMoves(target);
        }

        for (int moveOffset : Pawn.captureMoves) {
            target = pos + moveOffset * ((piece.color) ? 1 : -1);
            if (!piece.isValidMove(pos, target)) {
                continue;
            }

            moveList.startDirection();
            moveList.addMove(target);
        }
    }

    public static boolean pawnIsValidMove(Piece piece, int from, int to) {
        if (!isInside(to)) return false;

        int dir = piece.color ? 1 : -1;

        int rowFrom = getRow(from);
        int rowTo = getRow(to);

        int colFrom = getCol(from);
        int colTo = getCol(to);

        int rowDiff = rowTo - rowFrom;
        int colDiff = Math.abs(colTo - colFrom);

        // forward move
        if (colDiff == 0 && rowDiff == dir)
            return true;

        // capture move
        if (colDiff == 1 && rowDiff == dir)
            return true;

        return !piece.hasMoved && colDiff == 0 && rowDiff == dir * 2;
    }

    /**
     * get Moves für den Turm.
     * Gibt alle möglichen Züge zurück, ohne ander Schachfiguren zu beachten.
     * Moves werden nur durch die Boardgrenzen eingeschränkt
     * @param pos die jetzige position des Turms
     */
    public static void rookGetMoves(Piece piece, int pos, MoveList moveList) {
        // code schaut hässlich aus, ist aber nicht so ineffizient.
        // läuft immer noch O(N)
        moveList.startPiece();

        int dLeft = distanceLeftB(pos);
        int dTop = distanceTopB(pos);

        moveList.startDirection();
        for (int i = 1; i <= dLeft; i++) {
            moveList.addMove(pos + i * LEFT.offset);
        }

        moveList.startDirection();
        for (int i = 1; i <= (Board.sideLen - dLeft) - 1; i++) {
            moveList.addMove(pos + i * RIGHT.offset);
        }

        moveList.startDirection();
        for (int i = 1; i <= dTop; i++) {
            moveList.addMove(pos + i * UP.offset);
        }

        moveList.startDirection();
        for (int i = 1; i <= (Board.sideLen - dTop) - 1; i++) {
            moveList.addMove(pos + i * DOWN.offset);
        }
    }

    /**
     * is der Zug valide für einen Turm
     * @param from startpos
     * @param to endpos
     * @return ob der Zug sich in derselben Reihe oder Spalte aufenthält
     */
    public static boolean rookIsValidMove(Piece piece, int from, int to) {
        if (!isInside(to)) return false;

        return getRow(from) == getRow(to)
                || getCol(from) == getCol(to);
    }

    public static boolean knightIsValidMove(Piece piece, int from, int to) {
        if (!isInside(to)) return false;

        int r = rowDiff(from, to);
        int c = colDiff(from, to);

        return (r == 2 && c == 1) || (r == 1 && c == 2);
    }

    public static void bishopGetMoves(Piece piece, int pos, MoveList moveList) {
        // code shaut hässlich aus ist aber nicht so uneffizient.
        // läuft immer noch O(N)
        moveList.startPiece();

        int dLeft = distanceLeftB(pos);
        int dTop = distanceTopB(pos);
        int dRight = distanceRightB(pos);
        int dBott = distanceBottomB(pos);

        // lönge der Diagonale ist das minimum zwischen den seiten

        moveList.startDirection();
        for (int i = 1; i <= Math.min(dLeft, dTop); i++) {
            moveList.addMove(pos + i * UP_L.offset);
        }

        moveList.startDirection();
        for (int i = 1; i <= (Math.min(dRight, dTop)); i++) {
            moveList.addMove(pos + i * UP_R.offset);
        }

        moveList.startDirection();
        for (int i = 1; i <= Math.min(dBott, dRight); i++) {
            moveList.addMove(pos + i * DOWN_R.offset);
        }

        moveList.startDirection();
        for (int i = 1; i <= Math.min(dBott, dLeft); i++) {
            moveList.addMove(pos + i * DOWN_L.offset);
        }
    }

    public static boolean bishopIsValidMove(Piece piece, int from, int to) {
        if (!isInside(to)) return false;

        return getRow(from) == getRow(to)
                || getCol(from) == getCol(to);
    }

    public static void queenGetMoves(Piece piece, int pos, MoveList moveList) {
        // code shaut hässlich aus ist aber nicht so uneffizient.
        // läuft immer noch O(N)
        moveList.startPiece();

        int dLeft = distanceLeftB(pos);
        int dTop = distanceTopB(pos);
        int dRight = distanceRightB(pos);
        int dBott = distanceBottomB(pos);

        moveList.startDirection();
        for (int i = 1; i <= dLeft; i++) {
            moveList.addMove(pos + i * LEFT.offset);
        }

        moveList.startDirection();
        for (int i = 1; i <= (Board.sideLen - dLeft) - 1; i++) {
            moveList.addMove(pos + i * RIGHT.offset);
        }

        moveList.startDirection();
        for (int i = 1; i <= dTop; i++) {
            moveList.addMove(pos + i * UP.offset);
        }

        moveList.startDirection();
        for (int i = 1; i <= (Board.sideLen - dTop) - 1; i++) {
            moveList.addMove(pos + i * DOWN.offset);
        }

        // lönge der Diagonale ist das minimum zwischen den seiten

        moveList.startDirection();
        for (int i = 1; i <= Math.min(dLeft, dTop); i++) {
            moveList.addMove(pos + i * UP_L.offset);
        }

        moveList.startDirection();
        for (int i = 1; i <= (Math.min(dRight, dTop)); i++) {
            moveList.addMove(pos + i * UP_R.offset);
        }

        moveList.startDirection();
        for (int i = 1; i <= Math.min(dBott, dRight); i++) {
            moveList.addMove(pos + i * DOWN_R.offset);
        }

        moveList.startDirection();
        for (int i = 1; i <= Math.min(dBott, dLeft); i++) {
            moveList.addMove(pos + i * DOWN_L.offset);
        }
    }

    public static boolean queenIsValidMove(Piece piece, int from, int to) {
        if (!isInside(to)) return false;

        int r = rowDiff(from, to);
        int c = colDiff(from, to);

        return r == c || r == 0 || c == 0;
    }

    public static void kingGetMoves(Piece piece, int pos, MoveList moveList) {
        moveList.startPiece();
        int[] mSet = piece.getMoveSet();

        for (int moveOffset : mSet) {
            int target = pos + moveOffset * ((piece.color) ? 1 : -1);
            if (!piece.isValidMove(pos, target)) {
                continue;
            }

            moveList.startDirection();
            moveList.addMove(
                    target);
        }
    }

    public static boolean kingIsValidMove(Piece piece, int from, int to) {
        if (!isInside(to)) return false;

        int r = rowDiff(from, to);
        int c = colDiff(from, to);

        return r <= 1 && c <= 2 && (r + c) != 0;
    }
}
