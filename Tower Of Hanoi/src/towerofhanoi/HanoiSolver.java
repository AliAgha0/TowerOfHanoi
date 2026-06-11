package towerofhanoi;

import java.util.Observable;

/**
 * // -------------------------------------------------------------------------
 * /** Hanoi solver class
 * 
 * @author ali_a
 * @version Mar 21, 2026
 */
public class HanoiSolver
    extends Observable

{
    // ~ Fields ................................................................
    private Tower left;
    private Tower center;
    private int numDisks;
    private Tower right;

    // ----------------------------------------------------------
    /**
     * Create a new HanoiSolver object.
     * 
     * @param numDisks
     *            number of disks
     */
    public HanoiSolver(int numDisks)
    {
        this.numDisks = numDisks;
        left = new Tower(Position.LEFT);
        center = new Tower(Position.CENTER);
        right = new Tower(Position.RIGHT);
    }


    // ----------------------------------------------------------
    /**
     * returns number of disks
     * 
     * @return integer
     */
    public int disks()
    {
        return numDisks;
    }


    /**
     * get tower method
     * 
     * @param pos
     *            position
     * @return tower
     */
    public Tower getTower(Position pos)
    {
        switch (pos)
        {
            case LEFT:
                return left;
            case RIGHT:
                return right;
            case CENTER:
                return center;
            default:
                return center;
        }
    }


    /**
     * to string method
     * 
     * @return String
     */
    public String toString()
    {
        return left.toString() + center.toString() + right.toString();
    }


    /**
     * move method
     * 
     * @param source
     * @param destination
     */
    private void move(Tower source, Tower destination)
    {
        Disk diskToMove = source.pop();
        destination.push(diskToMove);

        setChanged();

        notifyObservers(destination.position());
    }


    /**
     * solve tower method
     */
    private void solveTowers(
        int currentDisks,
        Tower startPole,
        Tower tempPole,
        Tower endPole)
    {
        if (currentDisks == 1)
        {
            move(startPole, endPole);
        }
        else
        {
            solveTowers(currentDisks - 1, startPole, endPole, tempPole);
            move(startPole, endPole);

            solveTowers(currentDisks - 1, tempPole, startPole, endPole);
        }
    }


    /**
     * solve method
     */
    public void solve()
    {
        solveTowers(numDisks, left, center, right);
    }

}
