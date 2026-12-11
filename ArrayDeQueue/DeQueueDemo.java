
package ArrayDeQueue;

import java.util.Deque;
import java.util.ArrayDeque;

public class DeQueueDemo
{
    public static void main(String[] args)
    {
        demoDeQueue();
    }

    public static void demoDeQueue()
    {
        Deque<Integer> myqueue = new ArrayDeque<>();

        // Insert elements
        myqueue.push(10);
        myqueue.push(20);
        myqueue.push(30);

        System.out.println(myqueue);

        // queue methods return true or false
        myqueue.offer(40);
        System.out.println(myqueue);

        myqueue.offerFirst(50);
        System.out.println(myqueue);

        myqueue.offerLast(60);
        System.out.println(myqueue);

        System.out.println(myqueue.poll());
        System.out.println(myqueue.pollFirst());
        System.out.println(myqueue.pollLast());


        // Queue methods they through the exeception
        myqueue.add(70);
        System.out.println(myqueue);

        myqueue.addFirst(80);
        System.out.println(myqueue);

        myqueue.addLast(90);
        System.out.println(myqueue);

        myqueue.removeFirst();
        System.out.println(myqueue);

        myqueue.removeLast();
        System.out.println(myqueue);

        myqueue.pop();
        System.out.println(myqueue);

        System.out.println(myqueue.peek());
        System.out.println(myqueue.peekFirst());
        System.out.println(myqueue.peekLast());
    }
}
