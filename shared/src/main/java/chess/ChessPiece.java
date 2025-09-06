package chess;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/**
 * Represents a single chess piece
 * <p>
 * Note: You can add to this class, but you may not alter
 * signature of the existing methods.
 */
public class ChessPiece {
    private final ChessGame.TeamColor pieceColor;
    private final ChessPiece.PieceType type;

    public ChessPiece(ChessGame.TeamColor pieceColor, ChessPiece.PieceType type) {
        this.pieceColor = pieceColor;
        this.type = type;
    }

    /**
     * The various different chess piece options
     */
    public enum PieceType {
        KING,
        QUEEN,
        BISHOP,
        KNIGHT,
        ROOK,
        PAWN
    }

    /**
     * @return Which team this chess piece belongs to
     */
    public ChessGame.TeamColor getTeamColor() {
        return pieceColor;
    }

    /**
     * @return which type of chess piece this piece is
     */
    public PieceType getPieceType() {
        return type;
    }

    /**
     * Calculates all the positions a chess piece can move to
     * Does not take into account moves that are illegal due to leaving the king in
     * danger
     *
     * @return Collection of valid moves
     */
    public Collection<ChessMove> pieceMoves(ChessBoard board, ChessPosition myPosition) {
        if (this.getPieceType() == PieceType.ROOK){
            return rookHelper(board, myPosition);
        }
        else if (this.getPieceType()==PieceType.BISHOP){
            return bishopHelper(board, myPosition);
        }
        else if (this.getPieceType()==PieceType.QUEEN){
            return queenHelper(board, myPosition);
        }
        else if (this.getPieceType()==PieceType.KNIGHT){
            return knightHelper(board, myPosition);
        }
        else if (this.getPieceType()==PieceType.KING){
            return kingHelper(board, myPosition);
        }
        else if (this.getPieceType()==PieceType.PAWN){
            return pawnHelper(board, myPosition);
        }

        return List.of();
    }

    // rook helper function
    public Collection<ChessMove> rookHelper(ChessBoard board, ChessPosition myPosition){
        List<ChessMove> moves = new ArrayList<>();
        int[][] stepDirections = {
                {0,1},
                {1,0},
                {0, -1},
                {-1, 0}
        };

        for (int[] step : stepDirections){
            int rowStep = step[0];
            int colStep = step[1];
            int newRow = myPosition.getRow()+rowStep;
            int newCol = myPosition.getColumn()+colStep;

            while(newRow <=8 && newRow >=1 && newCol >=1 && newCol <=8){
                ChessPosition newPosition = new ChessPosition(newRow, newCol);
                ChessPiece enemy = board.getPiece(newPosition);

                if (enemy != null && enemy.getTeamColor() != this.getTeamColor()){
                    moves.add(new ChessMove(myPosition, newPosition, null));
                    break;
                }
                else if (enemy != null && enemy.getTeamColor()==this.getTeamColor()){
                    break;
                }
                else{
                    moves.add(new ChessMove(myPosition, newPosition, null));
                }

                newRow += rowStep;
                newCol +=colStep;
            }
        }

        return moves;
    }

    //bishop helper function
    public Collection<ChessMove> bishopHelper(ChessBoard board, ChessPosition myPosition){
        List<ChessMove> moves = new ArrayList<>();
        int[][] stepDirections = {
                {1,1},
                {1,-1},
                {-1, 1},
                {-1, -1}
        };

        for (int[] step : stepDirections){
            int rowStep = step[0];
            int colStep = step[1];
            int newRow = myPosition.getRow()+rowStep;
            int newCol = myPosition.getColumn()+colStep;

            while(newRow <=8 && newRow >=1 && newCol >=1 && newCol <=8){
                ChessPosition newPosition = new ChessPosition(newRow, newCol);
                ChessPiece enemy = board.getPiece(newPosition);

                if (enemy != null && enemy.getTeamColor() != this.getTeamColor()){
                    moves.add(new ChessMove(myPosition, newPosition, null));
                    break;
                }
                else if (enemy != null && enemy.getTeamColor()==this.getTeamColor()){
                    break;
                }
                else{
                    moves.add(new ChessMove(myPosition, newPosition, null));
                }

                newRow += rowStep;
                newCol +=colStep;
            }
        }

        return moves;
    }

    //queen helper function
    public Collection<ChessMove> queenHelper(ChessBoard board, ChessPosition myPosition){
        List<ChessMove> moves = new ArrayList<>();
        int[][] stepDirections = {
                {1,1},
                {1,-1},
                {-1, 1},
                {-1, -1},
                {0, 1},
                {1, 0},
                {0, -1},
                {-1, 0}
        };

        for (int[] step : stepDirections){
            int rowStep = step[0];
            int colStep = step[1];
            int newRow = myPosition.getRow()+rowStep;
            int newCol = myPosition.getColumn()+colStep;

            while(newRow <=8 && newRow >=1 && newCol >=1 && newCol <=8){
                ChessPosition newPosition = new ChessPosition(newRow, newCol);
                ChessPiece enemy = board.getPiece(newPosition);

                if (enemy != null && enemy.getTeamColor() != this.getTeamColor()){
                    moves.add(new ChessMove(myPosition, newPosition, null));
                    break;
                }
                else if (enemy != null && enemy.getTeamColor()==this.getTeamColor()){
                    break;
                }
                else{
                    moves.add(new ChessMove(myPosition, newPosition, null));
                }

                newRow += rowStep;
                newCol +=colStep;
            }
        }

        return moves;
    }

    //knight helper function
    public Collection<ChessMove> knightHelper(ChessBoard board, ChessPosition myPosition){
        List<ChessMove> moves = new ArrayList<>();
        int[][] knightMoves = {
                {2,1},
                {-2,1},
                {1, 2},
                {-1, 2},
                {1, -2},
                {-1, -2},
                {2, -1},
                {-2, -1}
        };

        for (int[] move : knightMoves){
            int rowJump = move[0];
            int colJump = move[1];
            int newRow = myPosition.getRow()+rowJump;
            int newCol = myPosition.getColumn()+colJump;

            if(newRow <=8 && newRow >=1 && newCol >=1 && newCol <=8){
                ChessPosition newPosition = new ChessPosition(newRow, newCol);
                ChessPiece enemy = board.getPiece(newPosition);

                if (enemy != null && enemy.getTeamColor() != this.getTeamColor()){
                    moves.add(new ChessMove(myPosition, newPosition, null));
                }
                else if (enemy != null && enemy.getTeamColor()==this.getTeamColor()){
                    continue;
                }
                else{
                    moves.add(new ChessMove(myPosition, newPosition, null));
                }
            }
        }

        return moves;
    }

    //king helper function
    public Collection<ChessMove> kingHelper(ChessBoard board, ChessPosition myPosition){
        List<ChessMove> moves = new ArrayList<>();
        int[][] knightMoves = {
                {0,1},
                {0,-1},
                {1, 0},
                {-1, 0},
                {1, 1},
                {1, -1},
                {-1, -1},
                {-1, 1}
        };

        for (int[] move : knightMoves){
            int rowJump = move[0];
            int colJump = move[1];
            int newRow = myPosition.getRow()+rowJump;
            int newCol = myPosition.getColumn()+colJump;

            if(newRow <=8 && newRow >=1 && newCol >=1 && newCol <=8){
                ChessPosition newPosition = new ChessPosition(newRow, newCol);
                ChessPiece enemy = board.getPiece(newPosition);

                if (enemy != null && enemy.getTeamColor() != this.getTeamColor()){
                    moves.add(new ChessMove(myPosition, newPosition, null));
                }
                else if (enemy != null && enemy.getTeamColor()==this.getTeamColor()){
                    continue;
                }
                else{
                    moves.add(new ChessMove(myPosition, newPosition, null));
                }
            }
        }

        return moves;
    }

    //pawn helper function
    public Collection<ChessMove> pawnHelper(ChessBoard board, ChessPosition myPosition){
        List<ChessMove> moves = new ArrayList<>();
        //black pawn movement
        if(this.getTeamColor() == ChessGame.TeamColor.BLACK){
            int currentRow = myPosition.getRow();
            int currentCol = myPosition.getColumn();

            if (currentRow>1){
                ChessPosition oneStep = new ChessPosition(currentRow-1, currentCol);
                ChessPiece pieceAtNewPosition = board.getPiece(oneStep);
                if (pieceAtNewPosition == null){
                    if (oneStep.getRow()==1) {
                        moves.add(new ChessMove(myPosition, oneStep, PieceType.ROOK));
                        moves.add(new ChessMove(myPosition, oneStep, PieceType.QUEEN));
                        moves.add(new ChessMove(myPosition, oneStep, PieceType.BISHOP));
                        moves.add(new ChessMove(myPosition, oneStep, PieceType.KNIGHT));
                    }
                    else {
                        moves.add(new ChessMove(myPosition, oneStep, null));

                    }
                }
                int[] capturableColumns = {
                        currentCol-1, currentCol+1
                };
                for (int col: capturableColumns){
                    if(col>=1 && col <=8) {
                        ChessPosition diagonalCapture = new ChessPosition(currentRow - 1, col);
                        ChessPiece capturablePiece = board.getPiece(diagonalCapture);
                        if (capturablePiece != null && capturablePiece.getTeamColor() == ChessGame.TeamColor.WHITE) {
                            if (diagonalCapture.getRow() == 1) {
                                moves.add(new ChessMove(myPosition, diagonalCapture, PieceType.ROOK));
                                moves.add(new ChessMove(myPosition, diagonalCapture, PieceType.QUEEN));
                                moves.add(new ChessMove(myPosition, diagonalCapture, PieceType.BISHOP));
                                moves.add(new ChessMove(myPosition, diagonalCapture, PieceType.KNIGHT));
                            } else {
                                moves.add(new ChessMove(myPosition, diagonalCapture, null));

                            }
                        }
                    }


                }
                if(currentRow==7){
                    ChessPosition doubleMove = new ChessPosition(currentRow - 2, currentCol);
                    ChessPiece pieceAtJump = board.getPiece(doubleMove);
                    if (pieceAtNewPosition==null && pieceAtJump == null){
                        moves.add(new ChessMove(myPosition, doubleMove, null));
                    }

                }
            }

        }

        //white pawn movement
        if(this.getTeamColor() == ChessGame.TeamColor.WHITE){
            int currentRow = myPosition.getRow();
            int currentCol = myPosition.getColumn();

            if (currentRow<8){
                ChessPosition oneStep = new ChessPosition(currentRow+1, currentCol);
                ChessPiece pieceAtNewPosition = board.getPiece(oneStep);
                if (pieceAtNewPosition == null){
                    if (oneStep.getRow()==8) {
                        moves.add(new ChessMove(myPosition, oneStep, PieceType.ROOK));
                        moves.add(new ChessMove(myPosition, oneStep, PieceType.QUEEN));
                        moves.add(new ChessMove(myPosition, oneStep, PieceType.BISHOP));
                        moves.add(new ChessMove(myPosition, oneStep, PieceType.KNIGHT));
                    }
                    else {
                        moves.add(new ChessMove(myPosition, oneStep, null));

                    }
                }
                int[] capturableColumns = {
                        currentCol-1, currentCol+1
                };
                for (int col: capturableColumns){
                    if(col>=1 && col <=8) {
                        ChessPosition diagonalCapture = new ChessPosition(currentRow + 1, col);
                        ChessPiece capturablePiece = board.getPiece(diagonalCapture);
                        if (capturablePiece != null && capturablePiece.getTeamColor() == ChessGame.TeamColor.BLACK) {
                            if (diagonalCapture.getRow() == 8) {
                                moves.add(new ChessMove(myPosition, diagonalCapture, PieceType.ROOK));
                                moves.add(new ChessMove(myPosition, diagonalCapture, PieceType.QUEEN));
                                moves.add(new ChessMove(myPosition, diagonalCapture, PieceType.BISHOP));
                                moves.add(new ChessMove(myPosition, diagonalCapture, PieceType.KNIGHT));
                            } else {
                                moves.add(new ChessMove(myPosition, diagonalCapture, null));

                            }
                        }
                    }


                }
                if(currentRow==2){
                    ChessPosition doubleMove = new ChessPosition(currentRow + 2, currentCol);
                    ChessPiece pieceAtJump = board.getPiece(doubleMove);
                    if (pieceAtNewPosition==null && pieceAtJump == null){
                        moves.add(new ChessMove(myPosition, doubleMove, null));
                    }

                }
            }

        }

       return moves;

    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ChessPiece that = (ChessPiece) o;
        return pieceColor == that.pieceColor && type == that.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(pieceColor, type);
    }
}
