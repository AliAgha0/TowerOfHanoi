package towerofhanoi;

import student.TestableRandom;
import cs2.Shape;
import java.awt.Color;

/**
 * // -------------------------------------------------------------------------
 * /** disk class
 * 
 * @author ali_a
 * @version Mar 21, 2026
 */
public class Disk
    extends Shape
    implements Comparable<Disk>
{
    // ~ Fields ................................................................

    // ~ Constructors ..........................................................
    // ----------------------------------------------------------
    /**
     * Create a new Disk object.
     * 
     * @param width
     *            width
     */
    public Disk(int width)
    {
        super(0, 0, width, 15);

        TestableRandom generator = new TestableRandom();
        int r = generator.nextInt(256);
        int g = generator.nextInt(256);
        int b = generator.nextInt(256);

        this.setBackgroundColor(new Color(r, g, b));
    }
    // ~Public Methods ........................................................


    /**
     * compare to method
     * 
     * @param otherDisk
     *            other disk
     * @return int
     */
    public int compareTo(Disk otherDisk)
    {
        if (otherDisk == null)
        {
            throw new IllegalArgumentException("null disk");
        }
        return this.getWidth() - otherDisk.getWidth();
    }


    /**
     * to String method
     * 
     * @return String
     */
    public String toString()
    {
        return String.valueOf(this.getWidth());
    }


    /**
     * equals method
     * 
     * @param obj
     *            object
     * @return false or true
     */
    public boolean equals(Object obj)
    {
        if (this == obj)
        {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass())
        {
            return false;
        }

        Disk other = (Disk)obj;
        return this.getWidth() == other.getWidth();
    }
}
