package towerofhanoi;

/**
 * // -------------------------------------------------------------------------
 * /** disk test class
 * 
 * @author ali_a
 * @version Mar 22, 2026
 */
public class DiskTest
    extends student.TestCase
{
    // ~ Fields ................................................................
    private Disk disk5;
    private Disk disk10;

    // ~ Constructors ..........................................................

    // ~Public Methods ........................................................
    /**
     * set up method
     */
    public void setUp()
    {
        disk10 = new Disk(10);
        disk5 = new Disk(5);

    }


    /**
     * test compare to
     */
    public void testCompareTo()
    {
        assertTrue(disk5.compareTo(disk10) < 0);
        assertTrue(disk10.compareTo(disk5) > 0);

        Disk disk0 = new Disk(5);

        assertEquals(0, disk5.compareTo(disk0));
        Exception thrown = null;
        try
        {
            disk5.compareTo(null);

        }
        catch (Exception e)
        {
            thrown = e;
        }
        assertTrue(thrown instanceof IllegalArgumentException);
    }


    /**
     * test to string
     */
    public void testToString()
    {
        assertEquals("5", disk5.toString());
    }


    /**
     * test equals
     */
    public void testEquals()
    {
        Disk disk0 = new Disk(5);
        assertTrue(disk5.equals(disk5));
        assertTrue(disk5.equals(disk0));
        assertFalse(disk5.equals(disk10));
        assertFalse(disk5.equals("String"));
        assertFalse(disk5.equals(null));
    }
}
