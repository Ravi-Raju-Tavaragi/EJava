package Generics;

import java.util.ArrayList;

public class NewStack
{
    ArrayList<Integer> stack = new ArrayList<>();

    private int size = 0;

    public NewStack(int size)
    {
        this.size = size;
    }

    public void push(Integer data)
    {
        if(stack.size() == this.size)
        {
            System.out.println("Stack is full");
            return ;
        }

        stack.addLast(data);
    }

    public Integer pop()
    {
        if(stack.size() > 0)
        {
            return stack.removeLast();
        }
        else
        {
            return -100;
        }
    }

    public Integer peek()
    {
        if(stack.size() > 0)
        {
            return stack.getLast();
        }
        else
        {
            return -100;
        }
    }

    public boolean isEmpty()
    {
        if(stack.size() == 0)
            return true;
        else
            return false;
    }
    

    public void print()
    {
        for (Integer stackELM : stack) 
        {
            System.out.print(stackELM+" ");    
        }
    }
}
