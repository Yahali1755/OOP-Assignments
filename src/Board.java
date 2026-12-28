import java.util.List;

/**
 * Board — concrete board. Complete the transport lookup below.
 *
 * <p>The size and the immutable entity list are held by
 * {@link AbstractBoard} ({@code getSize()} and {@code entities()} are
 * provided); implement {@link #getDestination(int)}.
 *
 * @author Yahali Mashiach ID 214007346
 * © 2026
 */
public class Board extends AbstractBoard {
    /**
     * Construct an immutable board.
     *
     * @param size     the number of cells on the board
     * @param entities the snakes and ladders on this board
     */
    public Board(int size, List<BoardEntity> entities) {
        super(size, entities);
    }

    /**
     * <b>Stub:</b> implement this method.
     *
     * <p>Return the destination cell after applying any snake or ladder
     * starting at {@code cell}, or {@code cell} itself if none.
     *
     * @param cell the cell to query
     * @return the cell to move to
     */
    @Override
    public int getDestination(int cell) {
        // Iterate through entities, if there is an entity in the cell return its end.
        for (BoardEntity entity : entities()) {
            if (entity.getStart() == cell) {
                return entity.getEnd();
            }
        }

        return cell;
    }
}
