package towerofhanoi;

/**
 * // -------------------------------------------------------------------------
 * /** Hanoi solver test
 * 
 * @author ali_a
 * @version Mar 22, 2026
 */
public class HanoiSolverTest
    extends student.TestCase
{
    // ~ Fields ................................................................
    private HanoiSolver solver;
    // ~ Constructors ..........................................................

    // ~Public Methods ........................................................
    /**
     * set up method
     */
    public void setUp()
    {
        solver = new HanoiSolver(3);
    }


    /**
     * test get tower method
     */
    public void testGetTower()
    {
        assertEquals(Position.LEFT, solver.getTower(Position.LEFT).position());
        assertEquals(
            Position.RIGHT,
            solver.getTower(Position.RIGHT).position());
        assertEquals(
            Position.CENTER,
            solver.getTower(Position.DEFAULT).position());
    }


    /**
     * test to string method
     */
    public void testToString()
    {
        solver.getTower(Position.LEFT).push(new Disk(5));
        solver.getTower(Position.CENTER).push(new Disk(10));
        assertEquals("[5][10][]", solver.toString());
    }


    /**
     * test solve
     */
    public void testSolve()
    {
        solver.getTower(Position.LEFT).push(new Disk(15));
        solver.getTower(Position.LEFT).push(new Disk(10));
        solver.getTower(Position.LEFT).push(new Disk(5));

        solver.solve();

        assertEquals(0, solver.getTower(Position.LEFT).size());
        assertEquals(0, solver.getTower(Position.CENTER).size());
        assertEquals(3, solver.getTower(Position.RIGHT).size());
        assertEquals("5", solver.getTower(Position.RIGHT).pop().toString());
    }


    /**
     * tests disks
     */
    public void testNumDisks()
    {

        assertEquals(3, solver.disks());
    }
}
