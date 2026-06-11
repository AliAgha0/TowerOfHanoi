package towerofhanoi;

/**
 * // -------------------------------------------------------------------------
 * /** project runner class
 * 
 * @author ali_a
 * @version Mar 21, 2026
 */
public class ProjectRunner
{
    // ~ Fields ................................................................

    // ~ Constructors ..........................................................

    // ~Public Methods ........................................................
    /**
     * main method
     * 
     * @param args
     */
    public static void main(String[] args)
    {
        int disks = 5;
        if (args.length == 1)
        {
            disks = Integer.parseInt(args[0]);
        }

        HanoiSolver game = new HanoiSolver(disks);

        new PuzzleWindow(game);
    }
}
