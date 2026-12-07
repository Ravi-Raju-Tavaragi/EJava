// Queue using linked list
// Insertion : Rear
// Deletion : Front
// FIFO(Fisrt in first out)
// Time Complexity : 
// Enqueu : O(1)
// Dequeue : O(1)
// Peek : O(1)
// Display : O(n)
// IsEmpty : O(1)
// Space Compelxity : One node uses O(1) space  therefore total space used is O(n)
package QueueLinkedList;

public class QueueLL
{
    // Initially queue has no nodes 
    // Hence, front = null, rear = null
    // front points to 1st node
    // rear points to last node
    Node front; // null --  Java
    Node rear; // null

    QueueLL()
    {
        front = null; // for safety you do this even though java ahas already set these to null
        rear = null;
    }

    //isEmpty()
    public boolean isEmpty()
    {
        return front == null;
    }

    //enqueue()
    public void enqueue(int value)
    {
        //Step 1 : crete a new node
        Node newNode = new Node();

        //step 2 : Check if the queue is empty
        if(isEmpty())
        {
            front = newNode;
            rear = newNode;
        }
        //step 3 : queue already has nodes
        else
        {
            rear.next = newNode; // connect last node to new Node
            rear = newNode; // move rear
        }

        System.out.println(value + " Inserted");
    }

    //dequeue()
    public int dequeue()
    {
        //Step 1 : check is empty
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        //step 2 : store deleted value
        int value = front.data;

        // Step 3 : Move front
        front = front.next;

        //Step 4 : If queue became empty, rear aslo shud become null
        if(front == null)
        {
            rear = null;
        }

        // return deleted value
        return value;
    }

    //peek() / front()
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue Is Empty");
            return -1;
        }
        return front.data;
    }

    //display()
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Quqeue is empty");
            return;
        }

        Node temp = front;

        while(temp != null)
        {
            System.out.println(temp.data);

            if(temp.next != null)
            {
                System.out.println("-->");

            }
            temp = temp.next;
        }
        System.out.println("<--Rear");
    }
}
