package games.dummy;

import common.util.board.Board;
import common.util.board.Position;
import game.TwoPhaseMoveState;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents the states of a dummy two-player game that was created purely for
 * demonstration purposes. The game is played on a board with
 * {@value BOARD_SIZE} rows and columns. Each corner square of the board
 * contains a coin; all the other squares are empty. The players move in
 * alternating turns. On each turn, a coin must be moved to an 8-adjacent empty
 * square. The player who moves a coin to the middle square of the board wins
 * the game.
 */
public class DummyState implements TwoPhaseMoveState<Position, DummyState> {

    /**
     * The size of the game board.
     */
    public static final int BOARD_SIZE = 5;

    // The set of all possible moves
    private static final Set<TwoPhaseMove<Position>> MOVES = new HashSet<>();

    static {
        for (var position : Board.generatePositions(BOARD_SIZE, BOARD_SIZE)) {
            for (var neighbour : Board.getCompassNeighbors(position, BOARD_SIZE, BOARD_SIZE)) {
                MOVES.add(new TwoPhaseMove<>(position, neighbour));
            }
        }
    }

    private final boolean[][] board;

    private Player player;

    /**
     * Creates a {@code DummyState} object representing the initial state of
     * the game.
     */
    public DummyState() {
        board = new boolean[BOARD_SIZE][BOARD_SIZE];
        board[0][0] = board[0][BOARD_SIZE - 1] = board[BOARD_SIZE - 1][0] = board[BOARD_SIZE - 1][BOARD_SIZE - 1] = true;
        player = Player.PLAYER_1;
    }

    /**
     * Creates a deep copy of the specified {@code DummyState} object.
     *
     * @param other the object to be copied
     */
    public DummyState(DummyState other) {
        board = new boolean[BOARD_SIZE][];
        for (var i = 0; i < BOARD_SIZE; i++) {
            board[i] = other.board[i].clone();
        }
        player = other.player;
    }

    /**
     * {@return the player who moves next}
     */
    public Player getNextPlayer() {
        return player;
    }

    /**
     * {@return whether the game is over}
     */
    @Override
    public boolean isGameOver() {
        return board[BOARD_SIZE / 2][BOARD_SIZE / 2];
    }

    /**
     * {@return the status of the game}
     */
    @Override
    public Status getStatus() {
        if (!isGameOver()) {
            return Status.IN_PROGRESS;
        }
        return player == Player.PLAYER_2 ? Status.PLAYER_1_WINS : Status.PLAYER_2_WINS;
    }

    /**
     * {@return whether it is possible to move a coin from the source
     * position specified}
     *
     * @param from the source position from which a move is to be made
     */
    @Override
    public boolean isLegalToMoveFrom(Position from) {
        return isOnBoard(from) && !isEmpty(from) && hasEmptyNeighbor(from);
    }

    /**
     * {@return whether it is possible to move a coin from the source position
     * specified to the target position specified}
     *
     * @param move the move to be made
     */
    @Override
    public boolean isLegalMove(TwoPhaseMove<Position> move) {
        return isOnBoard(move.from())
                && !isEmpty(move.from())
                && isOnBoard(move.to())
                && isEmpty(move.to())
                && Board.isCompassNeighbor(move.from(), move.to());
    }

    /**
     * Moves a coin from the source position specified to the empty target
     * position specified.
     *
     * @param move the move to be made
     */
    @Override
    public void makeMove(TwoPhaseMove<Position> move) {
        board[move.from().row()][move.from().col()] = false;
        board[move.to().row()][move.to().col()] = true;
        player = player.opponent();
    }

    @Override
    public Set<TwoPhaseMove<Position>> getLegalMoves() {
        var moves = new HashSet<TwoPhaseMove<Position>>();
        for (var move : MOVES) {
            if (isLegalMove(move)) {
                moves.add(move);
            }
        }
        return moves;
    }

    private boolean hasEmptyNeighbor(Position p) {
        for (var neighbour : Board.getCompassNeighbors(p, BOARD_SIZE, BOARD_SIZE)) {
            if (isEmpty(neighbour)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isOnBoard(Position p) {
        return Board.isOnBoard(p, BOARD_SIZE, BOARD_SIZE);
    }

    private boolean isEmpty(Position p) {
        return !board[p.row()][p.col()];
    }

    @Override
    public DummyState copy() {
        return new DummyState(this);
    }

    @Override
    public String toString() {
        var sb = new StringBuilder();
        for (var i = 0; i < BOARD_SIZE; i++) {
            for (var j = 0; j < BOARD_SIZE; j++) {
                sb.append(board[i][j] ? 'O' : '_').append(' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    static void main() {
        var state = new DummyState();
        System.out.println(state);
    }

}
