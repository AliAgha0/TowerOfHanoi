package towerofhanoi;

// Virginia Tech Honor Code Pledge:
//
// Project 3 Spring 2025
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I
// accept the actions of those who do.
// -- Name (pid)

import cs2.Button;
import cs2.Shape;
import cs2.Window;
import cs2.WindowSide;

import java.awt.*;
import java.util.Observable;
import java.util.Observer;

/**
 * The main front-end work and the view for the Tower of Hanoi puzzle (Fall
 * 2024)
 *
 * @author Ali Agha
 * @version 3/18/2026
 */
public class PuzzleWindow
    implements Observer
{

    private HanoiSolver game;
    private Shape left;
    private Shape center;
    private Shape right;
    private Window window;
    /**
     * A factor in which the width of the disks are multiplied by
     */
    public static final int WIDTH_FACTOR = 12;
    /**
     * The vertical gap between each disk on the tower
     */
    public static final int DISK_GAP = 2;
    /**
     * The height of each disk on the tower
     */
    public static final int DISK_HEIGHT = 15;

    /**
     * Creates a new PuzzleWindow view for a given HanoiSolver game
     *
     * @param game
     *            the game to create a view for
     */
    public PuzzleWindow(HanoiSolver game)
    {
        this.game = game;
        game.addObserver(this);

        window = new Window("Tower of Hanoi");
        window.setSize(800, 600);

        // The height and Y location of each pole are the same
        int poleHeight = 200;
        int poleY = (window.getGraphPanelHeight() / 2) - (poleHeight / 2);
        left = new Shape(
            (200 - 15 / 2),
            poleY,
            15,
            poleHeight,
            new Color(50, 50, 50));
        center = new Shape(
            ((window.getGraphPanelWidth() / 2) - 15 / 2),
            poleY,
            15,
            poleHeight,
            new Color(50, 50, 50));
        right = new Shape(
            ((window.getGraphPanelWidth() - 200) - 15 / 2),
            poleY,
            15,
            poleHeight,
            new Color(50, 50, 50));

        Color poleColor = new Color(50, 50, 50);

        for (int width =
            (game.disks() + 1) * WIDTH_FACTOR; width > WIDTH_FACTOR; width -=
                WIDTH_FACTOR)
        {
            Disk nextDisk = new Disk(width);
            window.addShape(nextDisk);
            game.getTower(Position.LEFT).push(nextDisk);
            moveDisk(Position.LEFT);
        }

        window.addShape(left);
        window.addShape(center);
        window.addShape(right);

        Button solve = new Button("Solve");
        window.addButton(solve, WindowSide.SOUTH);
        solve.onClick(this, "clickedSolve");
    }


    /**
     * mode disk method
     * 
     * @param position
     */
    private void moveDisk(Position position)
    {
        Disk currentDisk = game.getTower(position).peek();
        Shape currentPole;
        Tower currentTower = game.getTower(position);

        if (position == Position.LEFT)
        {
            currentPole = left;
        }
        else if (position == Position.RIGHT)
        {
            currentPole = right;
        }
        else
        {
            currentPole = center;
        }

        int poleCenter = currentPole.getX() + (currentPole.getWidth() / 2);
        int newX = poleCenter - (currentDisk.getWidth() / 2);
        int poleBottomY = currentPole.getY() + currentPole.getHeight();
        int diskStackHeight = currentTower.size() * (DISK_HEIGHT + DISK_GAP);
        int newY = poleBottomY - diskStackHeight;
        currentDisk.moveTo(newX, newY);
    }


    /**
     * Updates the view whenever a disk is moved in the back-end
     *
     * @param o
     *            The observable that triggered the update
     * @param arg
     *            arguments sent by the game; should be a position
     */
    @Override
    public void update(Observable o, Object arg)
    {
        if (arg.getClass() == Position.class)
        {
            Position position = (Position)arg;
            moveDisk(position);
            sleep();
        }
    }


    /**
     * Runs when the Solve button is clicked, tells the puzzle to start solving
     *
     * @param button
     *            the button that was clicked
     */
    public void clickedSolve(Button button)
    {
        button.disable();
        new Thread() {
            public void run()
            {
                game.solve();
            }
        }.start();
    }


    /**
     * sleep method
     */
    private void sleep()
    {
        try
        {
            Thread.sleep(500);
        }
        catch (Exception e)
        {
        }
    }
}
