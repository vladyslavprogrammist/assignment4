package com.shpp.p2p.cs.vyevtushenko.assignment4;

import acm.graphics.GLabel;
import acm.graphics.GOval;
import acm.graphics.GRect;
import acm.util.RandomGenerator;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;
import java.awt.event.MouseEvent;

public class Assignment4Part1 extends WindowProgram {
    /**
     * Width and height of application window in pixels
     */
    public static final int APPLICATION_WIDTH = 400;
    public static final int APPLICATION_HEIGHT = 600;

    /**
     * Dimensions of the paddle
     */
    private static final int PADDLE_WIDTH = 60;
    private static final int PADDLE_HEIGHT = 10;

    /**
     * Offset of the paddle up from the bottom
     */
    private static final int PADDLE_Y_OFFSET = 30;

    /**
     * Number of bricks per row
     */
    private static final int NBRICKS_PER_ROW = 10;

    /**
     * Number of rows of bricks
     */
    private static final int NBRICK_ROWS = 10;

    /**
     * Separation between bricks
     */
    private static final int BRICK_SEP = 4;

    /** It's a bad idea to calculate brick width from APPLICATION_WIDTH */
    // private static final int BRICK_WIDTH =
    //        (APPLICATION_WIDTH - (NBRICKS_PER_ROW - 1) * BRICK_SEP) / NBRICKS_PER_ROW;

    /**
     * Height of a brick
     */
    private static final int BRICK_HEIGHT = 8;

    /**
     * Radius of the ball in pixels
     */
    private static final int BALL_RADIUS = 10;

    /**
     * Offset of the top brick row from the top
     */
    private static final int BRICK_Y_OFFSET = 70;

    /**
     * Number of turns
     */
    private static final int NTURNS = 3;

    private GRect racket;
    private GOval ball;
    private GRect[][] bricks = new GRect[NBRICK_ROWS][NBRICKS_PER_ROW];

    public void run() {
        paintBricks();
        paintWalls();
        paintRacket();
        for(int i = 0; i < NTURNS; i++) {
            GLabel text = new  GLabel("Brick " + (i + 1));
            text.setFont("Arial-BOLD-20");
            add(text, getWidth() / 2.0 - text.getWidth() / 2, 40);
            paintBall();
            addMouseListeners();
            moveBall();
            remove(ball);
        }
    }

    private void paintBricks() {
        double firstX = 5 + BRICK_SEP;
        double totalGaps = (NBRICKS_PER_ROW - 1) * BRICK_SEP;
        double brickWidth = (getWidth() - 2 * firstX - totalGaps) / NBRICKS_PER_ROW;

        Color[] colors = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.CYAN};

        for (int row = 0; row < NBRICK_ROWS; row++) {
            double y = BRICK_Y_OFFSET + row * (BRICK_HEIGHT + BRICK_SEP);
            Color rowColor = colors[(row / 2) % colors.length];

            for (int column = 0; column < NBRICKS_PER_ROW; column++) {
                double x = firstX + column * (brickWidth + BRICK_SEP);

                GRect brick = new GRect(x, y, brickWidth, BRICK_HEIGHT);
                brick.setColor(rowColor);
                brick.setFilled(true);
                add(brick);
                bricks[row][column] = brick;
            }
        }
    }

    private GRect findHitBrick(double x, double y) {
        double ballRight = x + ball.getWidth();
        double ballBottom = y + ball.getHeight();

        for (int row = 0; row < NBRICK_ROWS; row++) {
            for (int column = 0; column < NBRICKS_PER_ROW; column++) {
                GRect brick = bricks[row][column];

                if (brick == null) {
                    continue;
                }

                double brickRight = brick.getX() + brick.getWidth();
                double brickBottom = brick.getY() + brick.getHeight();

                boolean overlapsX = x < brickRight && ballRight > brick.getX();
                boolean overlapsY = y < brickBottom && ballBottom > brick.getY();

                if (overlapsX && overlapsY) {
                    bricks[row][column] = null;
                    return brick;
                }
            }
        }

        return null;
    }

    private void moveBall() {
        RandomGenerator rgen = RandomGenerator.getInstance();
        double vx = rgen.nextDouble(1.0, 3.0);
        double vy = 3.0;

        if (rgen.nextBoolean(0.5)) {
            vx = -vx;
        }

        while (ball.getY() + ball.getHeight() < getHeight() - 5) {
            double nextX = ball.getX() + vx;

            if (nextX < 5 || nextX + ball.getWidth() > getWidth() - 5) {
                vx = -vx;
            }

            if (ball.getY() + vy < 5) {
                vy = -vy;
            }

            double left = ball.getX() + vx;
            double right = left + ball.getWidth();
            double bottom = ball.getY() + ball.getHeight() + vy;

            if (vy > 0 && (getElementAt(left, bottom) == racket ||
                    getElementAt(right, bottom) == racket)) {
                vy = -vy;
            }

            GRect hit = findHitBrick(ball.getX() + vx, ball.getY() + vy);

            if (hit != null) {
                double ballRight = ball.getX() + ball.getWidth();
                double brickRight = hit.getX() + hit.getWidth();

                if (ballRight <= hit.getX() || ball.getX() >= brickRight) {
                    vx = -vx;
                } else {
                    vy = -vy;
                }

                remove(hit);
            }

            ball.move(vx, vy);
            pause(20);
        }
    }

    private void paintBall() {
        double diameter = BALL_RADIUS * 2;
        double x = getWidth() / 2.0 - BALL_RADIUS;
        double y = getHeight() / 2.0 - BALL_RADIUS;

        ball = new GOval(x, y, diameter, diameter);
        ball.setFilled(true);
        add(ball);
    }

    private void paintRacket() {
        double x = (getWidth() - PADDLE_WIDTH) / 2.0;
        double y = getHeight() - 5 - PADDLE_Y_OFFSET - PADDLE_HEIGHT;
        racket = new GRect(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
        racket.setFilled(true);
        add(racket);
    }

    public void mouseMoved(MouseEvent event) {
        double x = event.getX() - PADDLE_WIDTH / 2.0;

        if (x < 5) {
            x = 5;
        }

        if (x + PADDLE_WIDTH > getWidth() - 5) {
            x = getWidth() - 5 - PADDLE_WIDTH;
        }

        racket.setLocation(x, racket.getY());
    }

    private void paintWalls() {
        GRect walls = new GRect(5, 5, getWidth() - 10, getHeight() - 10);
        add(walls);
    }


}
