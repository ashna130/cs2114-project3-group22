package fastfoodsim.Model;

import fastfoodsim.View.Observer;
import java.util.ArrayList;
import java.util.List;

// import doublylinkedlist.DLList;

/**
 * This class handles the queue of orders using the inner Node class.
 * 
 * @param <T>
 * @author ashna
 * @version Nov 4, 2026
 */
public class Line<T>
{
    /**
     * The Node class creates the linked queue.
     * 
     * @param <Order>
     * @author ashna
     * @version Nov 4, 2026
     */
    private static class Node<T>
    {
        private Node<T> next;
        private Order data;

        public Node(Order d)
        {
            data = d;
        }


        public void setNext(Node<T> n)
        {
            next = n;
        }


        public Node<T> getNext()
        {
            return next;
        }


        public Order getData()
        {
            return data;
        }
    }

    private Node<Order> head;
    private Node<Order> tail;
    private int size;

    //private List<Observer> observers = new ArrayList<>();

    /**
     * Constructor
     */
    public Line()
    {
        // Order firstOrder = new Order();
        head = new Line.Node<Order>(null);
        tail = head;
        head.setNext(tail);
        size = 0;
    }


    /**
     * Adds order to end of queue.
     * 
     * @param order
     *            the order being added
     */
    public void enqueue(Order order)
    {
        Node<Order> newNode = new Node<Order>(order);
        tail.setNext(newNode);
        tail = newNode;
        if (size == 0)
        {
            head = tail;
        }
        size++;
        //notifyObservers();
    }


    /**
     * Removes order from front of the queue.
     * 
     * @return String order name
     */
    public String deque()
    {
        if (size == 0)
        {
            return "Empty Line";
        }
        String orderName = head.getData().toString();
        head = head.getNext();
        size--;
        //notifyObservers();

        return orderName;
    }


    /**
     * Returns the order at the front of the queue.
     * 
     * @return Order first order in line
     */
    public Order peek()
    {
        if (size == 0) {
            return null;
        }
        return head.getData();
    }

    // ----------------------------------------------------------
    /**
     * Place a description of your method here.
     * @param index The index of the entry you wish to peek at
     * @return Order the order at the specified index
     */
    public Order peek(int index) {
        if(size == 0 || index > size - 1) {
            return null;
        }
        Node<Order> current = head;
        for(int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.getData();
    }

    /**
     * Returns the number of orders in line.
     * 
     * @return int size of line
     */
    public int size()
    {
        return size;
    }


    /**
     * Returns true if queue is empty, else false.
     * 
     * @return boolean if queue is empty or not
     */
    public boolean isEmpty()
    {
        return size == 0;
    }


    @Override
    public String toString()
    {
        if (size == 0)
        {
            return " - (empty line)";
        }

        String toString = " - " + peek();
        for(int i = 1; i < size(); i++) {
            if(i >= 5) {
                toString += "\n - ...";
                i = size();
                break;
            }
            Order currentOrder = peek(i);
            if(currentOrder != null) {
                toString += "\n - " + currentOrder;
            }
        }
        
        return toString;
    }


    // ----------------------------------------------------------
    /**
     * Mutator for the observer field
     * 
     * @param o
     *            The observer to be added to the list of observers to update
     */
//    public void addObserver(Observer o)
//    {
//        observers.add(o);
//    }
//

//    /**
//     * Calls update for every observer
//     */
//    private void notifyObservers()
//    {
//        String display;
//        if (size == 0)
//        {
//            display = "Line is empty!";
//            System.out.println(display);
//        }
//        else
//        {
//            display = peek().toString();
//            // display = "Peeking";
//        }
//        for (Observer o : observers)
//        {
//            o.update(display, size);
//        }
//    }
}
