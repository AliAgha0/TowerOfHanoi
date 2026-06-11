package towerofhanoi;

import stack.StackInterface;
import java.util.EmptyStackException;

/**
 * // -------------------------------------------------------------------------
 * /** Linked stack method
 * 
 * @param <T>
 * @author ali_a
 * @version Mar 21, 2026
 */
public class LinkedStack<T>
    implements StackInterface<T>
{

    private int size;
    private Node<T> topNode;

    /**
     * linked stack constructor
     */
    public LinkedStack()
    {
        topNode = null;
        size = 0;
    }


    /**
     * clear method
     */
    @Override
    public void clear()
    {
        topNode = null;
        size = 0;

    }


    /**
     * is empty method
     * 
     * @return boolean
     */
    @Override
    public boolean isEmpty()
    {
        return size == 0;
    }


    /**
     * peek method
     * 
     * @return T
     */
    @Override
    public T peek()
    {
        if (isEmpty())
        {
            throw new EmptyStackException();
        }
        return topNode.getData();
    }


    /**
     * pop method
     * 
     * @return T
     */
    @Override
    public T pop()
    {
        if (isEmpty())
        {
            throw new EmptyStackException();
        }

        T data = topNode.getData();
        topNode = topNode.getNextNode();
        size--;
        return data;
    }


    /**
     * push method
     * 
     * @param anEntry
     */
    @Override
    public void push(T anEntry)
    {
        topNode = new Node<>(anEntry, topNode);
        size++;

    }


    /**
     * size method
     * 
     * @return int
     */
    public int size()
    {
        return size;
    }


    /**
     * to string method
     * 
     * @return String
     */
    public String toString()
    {
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = topNode;
        while (current != null)
        {
            sb.append(current.getData().toString());
            current = current.getNextNode();
            if (current != null)
            {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * //
     * -------------------------------------------------------------------------
     * /** private node class
     * 
     * @param <T>
     * @author ali_a
     * @version Mar 21, 2026
     */
    @SuppressWarnings("hiding")
    private class Node<T>
    {
        private T data;
        private Node<T> next;

        public Node(T data, Node<T> next)
        {
            this(data);
            this.setNextNode(next);
        }


        public Node(T data)
        {
            this.data = data;
        }


        public T getData()
        {
            return data;
        }


        public Node<T> getNextNode()
        {
            return next;
        }


        public void setNextNode(Node<T> nextNode)
        {
            this.next = nextNode;
        }
    }
}
