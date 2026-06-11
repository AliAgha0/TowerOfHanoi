package towerofhanoi;

/**
 * // -------------------------------------------------------------------------
 * /** Tower test class
 * 
 * @author ali_a
 * @version Mar 22, 2026
 */
public class TowerTest
    extends student.TestCase
{
    // ~ Fields ................................................................
    private Tower tower;
    private Disk bigDisk;
    private Disk smallDisk;
    // ~ Constructors ..........................................................

    // ~Public Methods ........................................................
    /**
     * set up method
     */
    public void setUp()
    {
        tower = new Tower(Position.LEFT);
        bigDisk = new Disk(10);
        smallDisk = new Disk(5);
    }


    /**
     * test position
     */
    public void testPosition()
    {
        assertEquals(Position.LEFT, tower.position());
    }


    /**
     * tests pushing null
     */
    public void testPushNull()
    {
        Exception thrown = null;
        try
        {
            tower.push(null);
        }
        catch (IllegalArgumentException e)
        {
            thrown = e;
        }
        assertNotNull(thrown);
    }


    /**
     * test push
     */
    public void testPush()
    {
        tower.push(bigDisk);
        assertEquals(1, tower.size());
        tower.push(smallDisk);
        assertEquals(2, tower.size());
    }


    /**
     * tests pushing big onto small
     */
    public void testPushBigOntoSmall()
    {
        tower.push(smallDisk);
        Exception thrown = null;
        try
        {
            tower.push(bigDisk);
        }
        catch (IllegalStateException e)
        {
            thrown = e;
        }
        assertNotNull(thrown);
    }
}
