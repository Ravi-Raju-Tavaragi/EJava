package ArrayDeQueue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class ImpQueueUsgStack
{
    Deque<Integer> addStack = new ArrayDeque<>();
    Deque<Integer> removeStack = new ArrayDeque<>();

    public void enQueue(Integer data)
    {
        addStack.push(data);
    }

    public Integer deQueue()
    {
        if(addStack.isEmpty() && removeStack.isEmpty())
        {
            System.out.println("Queue is empty");
            return -100;
        }

        int pop;

        if(!(removeStack.isEmpty()))
        {
            pop = removeStack.pop();
            return pop;
        }

        while(!(addStack.isEmpty())) 
        {
            removeStack.push(addStack.pop());
        }

        pop = removeStack.pop();
        return pop;

    }

    public Integer peek()
    {
        if(addStack.isEmpty() && removeStack.isEmpty())
        {
            System.out.println("Queue is empty");
            return -100;
        }

        if(!(removeStack.isEmpty()))
        {
           return removeStack.peek();
        }

        while(!(addStack.isEmpty())) 
        {
            removeStack.push(addStack.pop());
        }

        return removeStack.peek();
    } 

    public void disPlay()
    {
        if(addStack.isEmpty() && removeStack.isEmpty())
        {
            System.out.println("Queue is empty");
            return ;
        }

        if(!(removeStack.isEmpty()))
        {
           System.out.println(removeStack);
        }

        while(!(addStack.isEmpty())) 
        {
            removeStack.push(addStack.pop());
        }
        System.out.println(removeStack);
    }
    
}
