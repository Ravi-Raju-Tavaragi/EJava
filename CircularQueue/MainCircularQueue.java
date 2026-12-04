package CircularQueue;

public class MainCircularQueue
{
    public static void main(String[] args) 
    {
        CircularQueue cirQueue = new CircularQueue(7);

        cirQueue.enQueue(10);
        cirQueue.enQueue(20);
        cirQueue.enQueue(30);
        cirQueue.enQueue(40);
        cirQueue.enQueue(50);
        cirQueue.enQueue(60);
        
        cirQueue.display();
        System.out.println();

        System.out.println("Deleted : "+cirQueue.deQueue());
        System.out.println("Deleted : "+cirQueue.deQueue());

        cirQueue.display();
        System.out.println();

        cirQueue.enQueue(70);
        cirQueue.enQueue(80);

        cirQueue.display();
        System.out.println();
    }
    
}
