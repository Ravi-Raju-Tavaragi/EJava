package Generics;

import java.util.ArrayList;

public class StackArrayList
{
    int data;
    ArrayList<Integer> stack;
    int size;

    public StackArrayList(int size)
    {
        stack = new ArrayList<>();
        this.size = size;
    }

    public void push(Integer data)
    {
        stack.addLast(data);
    }

    public void pop()
    {
        if(stack.isEmpty())
        {
            System.out.println("Stack is empty");
        }

        stack.removeLast();
    }
}
