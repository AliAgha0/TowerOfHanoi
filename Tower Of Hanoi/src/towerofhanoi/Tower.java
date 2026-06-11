package towerofhanoi;

/**
 * // -------------------------------------------------------------------------
 * /** Tower class
 * 
 * @author ali_a
 * @version Mar 21, 2026
 */
public class Tower
    extends LinkedStack<Disk>
{
    // ~ Fields ................................................................
    private Position position;

    // ~ Constructors ..........................................................
    /**
     * tower constructor
     * 
     * @param position
     *            position
     */
    Tower(Position position)
    {
        super();
        this.position = position;
    }


    // ~Public Methods ........................................................
    /**
     * position method
     * 
     * @return Position position
     */
    public Position position()
    {
        return position;
    }


    /**
     * push method
     * 
     * @param disk
     *            disk
     */
    public void push(Disk disk)
    {
        if (disk == null)
        {
            throw new IllegalArgumentException("Disk is null");
        }
        if (isEmpty() || this.peek().compareTo(disk) > 0)
        {
            super.push(disk);
        }
        else
        {
            throw new IllegalStateException("Can't push");
        }

    }
}
