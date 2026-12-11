package ArrayDeQueue;

public class TestQuueue
{
    public static void main(String[] args) 
    {
        ImpQueueUsgStack queue = new ImpQueueUsgStack();

        queue.enQueue(10);
        queue.enQueue(20);
        queue.enQueue(30);
        queue.disPlay();

        System.out.println(queue.peek());
        
        System.out.println(queue.deQueue());
        System.out.println(queue.deQueue());
        System.out.println(queue.deQueue());
        queue.disPlay();
        System.out.println(queue.deQueue());
        
    }
    
}
