package DeQueueArray;

public class DEQueueArray
{
    //Step 1 : Declare varibales -- blueprint
    int front;
    int rear;
    int size;
    int[] deque; // many things

    //Step 2 : Constructor
    public DEQueueArray (int size)
    {
        this.size = size;
        deque = new int[size];
        //I nitially queue is empty
        front = -1;
        rear = -1;
    }

    // Insert from front
    public void insertFront(int value)
    {
        // Step 1 : Check overflow
        if((front == 0 && rear == size -1) || (front == rear + 1))
        {
            System.out.println("DEque Overflow");
            return;
        }

        // step 2 : empty Deque
        if(front == -1)
        {
            front =  rear = 0;
        }

        //step 3 : circular movement
        else if (front == 0)
        {
            front = size -1;
        }
        
        //step 4 : Move front backward
        else
        {
            front--;
        }

        //step 5 : insert element
        deque[front] = value;
            
    }

    //insert from rear
    public void insertRear(int value)
    {
        //step 1 : overflow check
        if((front == 0 && rear == size - 1) || (front == rear + 1))
        {
            System.out.println(" Overflow");
            return;

        }

        // step 2 : empty Deque
        if(front == -1)
        {
            front =  rear = 0;
        }

        //step 3 : circular movement
        else if (rear == size - 1)
        {
            rear = 0;
        }

        //step 4 : Move rear foraward
        else
        {
            rear++;
        }

        // step 5 : insert element
        deque[rear] = value;
    }

    // delete from front
    public int deleteFront()
    {
        // step 1 : Underflow
        if(front == -1)
        {
            System.out.println("Deque underflow");
            return -1;
        }

        int value = deque[front];

        //step 2 : single element
        if(front == rear)
        {
            front = rear -1;
        }

        //step 3 : circular movement
        else if (front == size - 1)
        {
            front = 0;
        }

        //step 4 : move front
        else
        {
            front++;
        }

        return value;
    }

    // delete from rear
    public int deleteRear()
    {
        // step 1 : underflow
        if(rear == -1)
        {
            System.out.println("Underflow");
            return -1;
        }

        int value = deque[rear];

        // step 2 : single element
        if(front == rear)
        {
            front = rear = -1;
        }

        // step 3 : circular movemenet
        else if (rear == 0)
        {
            rear = size - 1;
        }

        // step 4 :  move rear
        else
        {
            rear--;
        }

        return value;
    }

    //diaplay
    public void display()
    {
        if(front == -1) // empty
        {
            System.err.println(" DEque is empty");
            return;
        }

        System.out.println("DEque : ");

        int i = front;

        while(true)
        {
            System.out.println(deque[i] + " ");

            if(i == rear)
            {
                break;
            }

            i = (i + 1) % size;
        }

        System.out.println();
    }
    
}
