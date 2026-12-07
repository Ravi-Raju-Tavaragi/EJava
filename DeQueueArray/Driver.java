package DeQueueArray;

public class Driver
{
    public static void main(String[] args) 
    {
        DEQueueArray dq = new DEQueueArray(5);

        System.out.println(" Insert At Rear");
        dq.insertRear(10);
        dq.insertRear(20);
        dq.insertRear(30);

        System.out.println();

        System.out.println("Insert Front");
        dq.insertFront(5);
        dq.insertFront(2);

        dq.display();

        System.out.println();

        System.out.println("Delete Front : " + dq.deleteFront());
        dq.display();

        System.out.println();

        System.out.println("Del Rear : " + dq.deleteRear());
        dq.display();

        System.out.println();

        System.out.println("Insert Rear");
        dq.insertRear(40);
        dq.display();

        System.out.println();

        System.out.println("Insert Front");
        dq.insertFront(1);
        dq.display();
       

    }
    
}
