//circular queue using array
// approach :
// 1. one array location is always left empty ---- sacrifice
// bcoz : to avoid ambiguti of empty or full
// 2. front points to the loc bfr the first element (front == 0)
// 3. rear points to the last inserted element
// empty cond : front == rear
// full cond : (rear + 1) % size == front
// bcoz one location is always empty, an array of size N can store only N - 1 elements
// TimeCoplexity O(1) --> DeQ enQ
// space complexity O(n)

package CircularQueue;

public class CircularQueue
{
    int size;
    int front;
    int rear;
    int[] queue;

    // constructor creates a circular queue
    // initially front = 0 rear = 0
    // bcz queue is empty front == rear
    public CircularQueue(int size)
    {
        this.size = size;
        queue = new int[size];
        front = 0;
        rear = 0;
    }

    // check queue is full
    // Q becomes full when next posn rear becomes front
    public boolean isFull()
    {
        return (rear + 1) % size == front;
    }

    // check if empty
    // queue is empty when front == rear
    public boolean isEmpty()
    {
        return front == rear;
    }

    // insert element
    // check queue is full
    // move rear one step 
    // insert element
    public void enQueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is full");
            return ;
        }

        rear = (rear + 1) % size;
        queue[rear] = value;
    }

    // delete element
    // check queue is empty
    // move front one step 
    // return removed element
    public int deQueue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        front = (front + 1) % size;

        return queue[front];
    }

    // return front element
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return queue[(front + 1) % size];
    }

    //display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return ;
        }

        int i = (front + 1) % size;

        do
        {
            System.out.print(queue[i] + " ");
            i = (i + 1) % size;
        } while(i != (rear + 1) % size);

        System.out.println();
    }
}
