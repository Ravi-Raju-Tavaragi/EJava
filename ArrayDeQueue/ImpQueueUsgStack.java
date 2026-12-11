package ArrayDeQueue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class ImpQueueUsgStack
{
    public static void enQueue(int value)
    {
        Deque<Integer> myqueue = new ArrayDeque<>();
        Stack<Integer> mystack1 = new Stack<>();

        mystack1 = myqueue.push(value);
    }




    public static void main(String[] args) 
    {
        
    }
    
}
