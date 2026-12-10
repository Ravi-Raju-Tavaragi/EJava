package Generics;

public class TestNewStack
{
    public static void main(String[] args) 
    {
        NewStack stk = new NewStack(5);

        System.out.println(stk.pop());
        System.out.println(stk.peek());
        System.out.println();

        stk.push(10);
        stk.push(20);
        stk.push(30);
        stk.push(40);
        stk.push(50);
        stk.push(60);
        
        stk.print();


        
    }
    
}
