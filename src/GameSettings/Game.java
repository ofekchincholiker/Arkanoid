package GameSettings;

import GameObjects.Collidable;
import GameObjects.ScoreIndicator;
import GameObjects.Sprite;
import GameObjects.SpriteCollection;
import GameObjects.Paddle;
import GameObjects.Block;
import GameObjects.Ball;
import GameObjects.Rectangle;
import GameObjects.Velocity;
import GameObjects.Point;
import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.KeyboardSensor;
import java.awt.Color;


/**
 * The Game class initializes and runs the Arkanoid game.
 */
public class Game {
    private static final int GAME_WIDTH = 800;
    private static final int GAME_HEIGHT = 600;
    private static final int BALL_RADIUS = 3;
    private static final double BALL_SPEED = 2.5;
    private static final int BLOCK_WIDTH = 45;
    private static final int BLOCK_HEIGHT = 25;
    private static final int SCREEN_GAP = 30;
    private static final int NUM_ROWS = 6;
    private static final int BLOCKS_PER_ROW = 12;
    private static final Color DARK_BLUE = new Color(7, 90, 130);
    private static final Color YELLOW = new Color(244, 220, 0);
    private SpriteCollection sprites;
    private GameEnvironment gameEnvironment;
    private final GUI gui;
    private final biuoop.Sleeper sleeper;
    private final KeyboardSensor keyboard;
    private Counter remainingBlocks;
    private Counter remainingBalls;
    private Counter score;
    private ScoreIndicator scoreIndicator;

    /**
     * Constructs a new Game instance with a pre-existing GUI.
     *
     * @param gui the GUI window to use.
     */
    public Game(GUI gui) {
        this.sprites = new SpriteCollection();
        this.gameEnvironment = new GameEnvironment();
        this.gui = gui;
        this.sleeper = new biuoop.Sleeper();
        this.keyboard = gui.getKeyboardSensor();
        this.remainingBlocks = new Counter();
        this.remainingBalls = new Counter();
        this.score = new Counter();
        this.scoreIndicator = new ScoreIndicator(score);
    }

    /**
     * Constructs a new Game instance, creating its own GUI.
     */
    public Game() {
        this(new GUI("Arkanoid", GAME_WIDTH, GAME_HEIGHT));
    }

    /**
     * Adds a collidable object to the game.
     *
     * @param c the collidable object to add.
     */
    public void addCollidable(Collidable c) {
        this.gameEnvironment.addCollidable(c);
    }

    /**
     * Adds a sprite object to the game.
     *
     * @param s the sprite object to add.
     */
    public void addSprite(Sprite s) {
        this.sprites.addSprite(s);
    }

    /**
     * Initializes a new game: creates the blocks, balls, and paddle, and adds them to the game.
     */
    public void initialize() {
        BlockRemover blockRemover = new BlockRemover(this, remainingBlocks);
        BallRemover ballRemover = new BallRemover(this, remainingBalls);
        ScoreTrackingListener scoreTracking = new ScoreTrackingListener(score);

        Block frame = new Block(new Rectangle(new Point(SCREEN_GAP, SCREEN_GAP), GAME_WIDTH - (2 * SCREEN_GAP),
                GAME_HEIGHT, DARK_BLUE));
        Color gray = Color.gray;
        Block upperBorder = new Block(new Rectangle(new Point(0, 0), GAME_WIDTH, SCREEN_GAP, gray));
        Block leftBorder = new Block(new Rectangle(new Point(0, SCREEN_GAP), SCREEN_GAP,
                GAME_HEIGHT - SCREEN_GAP, gray));
        Block rightBorder = new Block(new Rectangle(new Point(GAME_WIDTH - SCREEN_GAP, SCREEN_GAP), SCREEN_GAP,
                GAME_HEIGHT - SCREEN_GAP, gray));
        Block death = new Block(new Rectangle(new Point(0, GAME_HEIGHT), GAME_WIDTH,
                0, DARK_BLUE));
        death.addHitListener(ballRemover);
        death.addToGame(this);
        upperBorder.addToGame(this);
        leftBorder.addToGame(this);
        rightBorder.addToGame(this);
        frame.addToGame(this);

        Ball ball1 = new Ball(new Point(400, 400), BALL_RADIUS, Color.WHITE, this.gameEnvironment);
        Velocity initialVelocity = Velocity.fromAngleAndSpeed(90, BALL_SPEED);
        ball1.setVelocity(initialVelocity);
        ball1.addToGame(this);
        this.remainingBalls.increase(1);

        Paddle paddle = new Paddle(new Point(375, 565), 100, 15, YELLOW, this.keyboard);
        paddle.addToGame(this);

        Color[] colors = {Color.cyan, Color.RED, Color.YELLOW, Color.GREEN, Color.BLUE, Color.ORANGE};
        int x = 770 - BLOCK_WIDTH; // Start from the right side of the screen
        int y = 100;
        for (int i = 0; i < NUM_ROWS; i++) {
            for (int j = 0; j < BLOCKS_PER_ROW - i; j++) {
                Block block = new Block(new Rectangle(new Point(x - j * BLOCK_WIDTH, y + i * BLOCK_HEIGHT),
                        BLOCK_WIDTH, BLOCK_HEIGHT, colors[i]));
                block.addHitListener(scoreTracking);
                block.addHitListener(blockRemover);
                this.remainingBlocks.increase(1);
                block.addToGame(this);
            }
        }
    }

    /**
     * Runs the game by drawing all sprites and notifying them that time has passed.
     *
     * @return the final score.
     */
    public int run() {
        int framesPerSecond = 60;
        int millisecondsPerFrame = 1000 / framesPerSecond;
        while (true) {
            long startTime = System.currentTimeMillis();
            DrawSurface d = gui.getDrawSurface();
            this.sprites.drawAllOn(d);
            scoreIndicator.drawOn(d);
            gui.show(d);
            this.sprites.notifyAllTimePassed();

            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }

            if (this.remainingBlocks.getValue() == 0) {
                score.increase(100);
            }

            if (this.remainingBalls.getValue() == 0 || this.remainingBlocks.getValue() == 0) {
                break;
            }
        }
        return score.getValue();
    }

    /**
     * Removes a collidable object from the game.
     *
     * @param c the collidable object to remove.
     */
    public void removeCollidable(Collidable c) {
        gameEnvironment.removeCollidable(c);
    }

    /**
     * Removes a sprite object from the game.
     *
     * @param s the sprite object to remove.
     */
    public void removeSprite(Sprite s) {
        sprites.removeSprite(s);
    }
}
