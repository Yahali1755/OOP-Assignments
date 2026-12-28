/**
 * GameEngineTest.
 *
 * @author Yahali Mashiach ID 214007346
 * © 2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;

class GameEngineTest {
    @Test
    void newPlayerStartsAtZero() {
        var player = GameFactory.player("Alice");
        assertEquals(0, player.getPosition());
    }

    @Test
    void getDestinationTest() {
        BoardEntity ladder = GameFactory.ladder(5, 45);
        BoardEntity snake = GameFactory.snake(99, 2);
        BoardEntity chainedLadder = GameFactory.ladder(10, 20);
        BoardEntity chainedSnake = GameFactory.snake(20, 3);
        AbstractBoard board = GameFactory.board(100, List.of(ladder, snake, chainedLadder, chainedSnake));

        // ladder hit
        assertEquals(45, board.getDestination(5));
        // snake hit
        assertEquals(2, board.getDestination(99));
        assertEquals(17, board.getDestination(17));
        // stops at first entity
        assertEquals(20, board.getDestination(10));
    }

    @Test
    void validateLadderCreation() {
        assertDoesNotThrow(() -> GameFactory.ladder(5, 45));

        assertThrows(IllegalArgumentException.class, () -> GameFactory.ladder(10, 10));
        assertThrows(IllegalArgumentException.class, () -> GameFactory.ladder(25, 10));
    }

    @Test
    void validateSnakeCreation() {
        assertDoesNotThrow(() -> GameFactory.snake(90, 2));

        assertThrows(IllegalArgumentException.class, () -> GameFactory.snake(10, 10));
        assertThrows(IllegalArgumentException.class, () -> GameFactory.snake(5, 15));
    }

    @Test
    void movePlayerTest() {
        AbstractPlayer player = GameFactory.player("yoram");

        AbstractPlayer newPlayer = player.moveTo(5);
        assertEquals(5, newPlayer.getPosition());
        assertEquals(0, player.getPosition());
        // check that a new player object is returned
        assertNotSame(player, newPlayer);
    }

    @Test
    void isOvershootTest() {
        AbstractBoard board = GameFactory.board(100, List.of());

        List<AbstractPlayer> players = List.of(
                GameFactory.player("moshe"),
                GameFactory.player("segev")

        );

        Dice dice = RandomDice.getInstance();
        AbstractGameEngine engine = GameFactory.engine(board, players, dice);

        assertTrue(engine.isOvershoot(98, 3));
        assertFalse(engine.isOvershoot(98, 2));
        assertFalse(engine.isOvershoot(4, 5));
    }

    @Test
    void applyRollTest() {
        AbstractBoard board = GameFactory.board(100, List.of(
            GameFactory.ladder(5, 45),
            GameFactory.snake(99, 2)
        ));

        List<AbstractPlayer> players = List.of(
                GameFactory.player("moshe"),
                GameFactory.player("segev")

        );

        Dice dice = RandomDice.getInstance();
        AbstractGameEngine engine = GameFactory.engine(board, players, dice);

        assertEquals(98, engine.applyRoll(98, 3));
        assertEquals(100, engine.applyRoll(98, 2));
        assertEquals(8, engine.applyRoll(6, 2));
        // ladder hit
        assertEquals(45, engine.applyRoll(2, 3));
        // snake hit
        assertEquals(2, engine.applyRoll(94, 5));
    }

    @Test
    void isWinningPositionTest() {
        AbstractBoard board = GameFactory.board(100, List.of(
            GameFactory.ladder(5, 45),
            GameFactory.snake(99, 2)
        ));

        List<AbstractPlayer> players = List.of(
                GameFactory.player("moshe"),
                GameFactory.player("segev")

        );

        Dice dice = RandomDice.getInstance();
        AbstractGameEngine engine = GameFactory.engine(board, players, dice);

        assertTrue(engine.isWinningPosition(100));
        assertFalse(engine.isWinningPosition(98));
        assertFalse(engine.isWinningPosition(101));
        assertFalse(engine.isWinningPosition(0));
    }

    private AbstractGameEngine baseGameEngine(AbstractBoard board, int[] rolls) {
        List<AbstractPlayer> players = List.of(
                GameFactory.player("moshe"),
                GameFactory.player("segev")
        );

        Dice dice = new RiggedDice(rolls);

        return GameFactory.engine(board, players, dice);
    }

    @Test
    void regularMovementTest() {
        AbstractBoard board = GameFactory.board(100, List.of());
        AbstractGameEngine engine = baseGameEngine(board, new int[]{3});

        engine.playTurn();
        TurnSnapshot turn = engine.getHistory().get(0);

        assertEquals(3, turn.getPlayers().get(0).getPosition());
        assertEquals("segev", engine.getCurrentPlayer().getName());
    }

    @Test
    void snakeMovementTest() {
        AbstractBoard board = GameFactory.board(100, List.of(
            GameFactory.snake(4, 2)
        ));
        AbstractGameEngine engine = baseGameEngine(board, new int[]{4});

        engine.playTurn();
        TurnSnapshot turn = engine.getHistory().get(0);

        assertEquals(2, turn.getPlayers().get(0).getPosition());
        assertEquals("segev", engine.getCurrentPlayer().getName());
    }

    @Test
    void ladderMovementTest() {
        AbstractBoard board = GameFactory.board(100, List.of(
            GameFactory.ladder(2, 4)
        ));
        AbstractGameEngine engine = baseGameEngine(board, new int[]{2});

        engine.playTurn();
        TurnSnapshot turn = engine.getHistory().get(0);

        assertEquals(4, turn.getPlayers().get(0).getPosition());
        assertEquals("segev", engine.getCurrentPlayer().getName());
    }

    @Test
    void overshootMovementTest() {
        AbstractBoard board = GameFactory.board(10, List.of());
        AbstractGameEngine engine = baseGameEngine(board, new int[]{6, 5});

        engine.playTurn();
        engine.playTurn();

        TurnSnapshot last = engine.getHistory().get(1);
        assertEquals(6, last.getPlayers().get(0).getPosition());
        assertEquals("segev", engine.getCurrentPlayer().getName());
    }
    @Test
    void winnerTest() {
        AbstractBoard board = GameFactory.board(5, List.of());
        AbstractGameEngine engine = baseGameEngine(board, new int[]{5});

        engine.playTurn();

        TurnSnapshot last = engine.getHistory().get(0);
        assertEquals(5, last.getPlayers().get(0).getPosition());
        assertTrue(engine.isWinningPosition(5));
        assertEquals(last.getPlayers().get(0), engine.getWinner());
        assertTrue(engine.isGameOver());
    }

    @Test
    void extraTurnOn6Test() {
        AbstractBoard board = GameFactory.board(10, List.of());
        AbstractGameEngine engine = baseGameEngine(board, new int[]{6, 5});

        engine.playTurn();
        engine.playTurn();

        TurnSnapshot last = engine.getHistory().get(1);
        assertEquals("moshe", last.getName());
        assertEquals("segev", engine.getCurrentPlayer().getName());
    }

    @Test
    void transportAndExtraTurnOn6Test() {
        AbstractBoard board = GameFactory.board(10, List.of(
                GameFactory.ladder(6, 8)
        ));
        AbstractGameEngine engine = baseGameEngine(board, new int[]{6});

        engine.playTurn();

        assertEquals(8, engine.getHistory().get(0).getPlayers().get(0).getPosition());
        assertEquals("moshe", engine.getCurrentPlayer().getName());
    }

    @Test
    void noExtraTurnOnOvershooting6Test() {
        AbstractBoard board = GameFactory.board(5, List.of());
        AbstractGameEngine engine = baseGameEngine(board, new int[]{6, 3});

        engine.playTurn();
        engine.playTurn();

        assertEquals(0, engine.getHistory().get(0).getPlayers().get(0).getPosition());
        assertEquals("segev", engine.getHistory().get(1).getName());
        assertEquals(3, engine.getHistory().get(1).getPlayers().get(1).getPosition());
    }

    @Test
    void randomDiceRangeTest() {
        Dice dice = RandomDice.getInstance();

        for (int i = 0; i < 200; i++) {
            int roll = dice.roll();

            assertTrue(roll >= 1 && roll <= 6);
        }
    }

    @Test
    void snapshotCorrectnessTest() {
        AbstractBoard board = GameFactory.board(10, List.of());
        AbstractGameEngine engine = baseGameEngine(board, new int[]{3});

        engine.playTurn();
        TurnSnapshot turn = engine.getHistory().get(0);

        assertEquals("moshe", turn.getName());
        assertEquals(3, turn.getRolled());
        assertEquals(3, turn.getPlayers().get(0).getPosition());
        assertEquals(0, turn.getPlayers().get(1).getPosition());
        // ensure that the snapshot is immutable
        assertThrows(UnsupportedOperationException.class, () -> turn.getPlayers().remove(0));
    }
}
