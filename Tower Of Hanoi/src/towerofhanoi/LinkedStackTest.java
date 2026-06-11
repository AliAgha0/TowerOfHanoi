package towerofhanoi;

import java.util.EmptyStackException;

/**
 * // -------------------------------------------------------------------------
 * /** Linked stack tests
 * 
 * @author ali_a
 * @version Mar 22, 2026
 */
public class LinkedStackTest
    extends student.TestCase
{
    // ~ Fields ................................................................
    private LinkedStack<String> stack;
    // ~ Constructors ..........................................................

    // ~Public Methods ........................................................
    /**
     * set up method
     */
    public void setUp()
    {
        stack = new LinkedStack<String>();
    }


    /**
     * test push and peek
     */
    public void testPushPeek()
    {
        stack.push("1");
        assertEquals(1, stack.size());
        assertEquals("1", stack.peek());
        stack.push("2");
        assertEquals(2, stack.size());
        assertEquals("2", stack.peek());
    }


    /**
     * test pop
     */
    public void testPop()
    {
        stack.push("1");
        stack.push("2");
        assertEquals("2", stack.pop());
        assertEquals(1, stack.size());
        stack.pop();
        assertTrue(stack.isEmpty());
    }


    /**
     * test exception
     */
    public void testEmptyStackException()
    {
        Exception exception = null;
        try
        {
            stack.peek();
        }
        catch (EmptyStackException e)
        {
            exception = e;
        }
        assertNotNull(exception);
    }


    /**
     * test exception
     */
    public void testException()
    {
        Exception exception = null;
        try
        {
            stack.pop();
        }
        catch (EmptyStackException e)
        {
            exception = e;
        }
        assertNotNull(exception);
    }


    /**
     * test to string
     */
    public void testToString()
    {
        assertEquals("[]", stack.toString());
        stack.push("1");
        stack.push("2");
        assertEquals("[2, 1]", stack.toString());
    }


    /**
     * test clear
     */
    public void testClear()
    {
        stack.push("1");
        stack.clear();
        assertEquals(0, stack.size());
    }
}
