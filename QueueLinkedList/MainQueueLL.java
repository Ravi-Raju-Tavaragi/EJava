package QueueLinkedList;

public class MainQueueLL
{
    public static void main(String[] args) 
    {
        QueueLL queue = new QueueLL();

        System.out.println("---------");
        System.out.println("Initially");
        System.out.println("-----------");

        queue.display();

        System.out.println();

        System.out.println("Is Empty : " + queue.isEmpty()); // true

        System.out.println("\n---------");
        System.out.println("Enqueue");
        System.out.println("-----------");

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        System.out.println();

        queue.display();

        System.out.println();

        System.out.println("Front Element : " + queue.peek());

        System.out.println();

        System.out.println("\n---------");
        System.out.println("Dequeue");
        System.out.println("-----------");

        System.out.println("Remove One Lement : " + queue.dequeue());

        System.out.println();

        queue.display();

        System.out.println();
        
        System.out.println("-------------------");

        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());

        System.out.println();

        queue.display();

        System.out.println();

        System.out.println("Is Empty : " + queue.isEmpty());

        System.out.println();

        System.out.println("Try one more dequeue");

        System.out.println(queue.dequeue());

        System.out.println();

        System.out.println("Try Peek");

        System.out.println(queue.peek());




    }
    
}
