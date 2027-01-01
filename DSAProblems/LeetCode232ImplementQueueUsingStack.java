/*
Implement a first in first out (FIFO) queue using only two stacks. The implemented queue should support all the functions of a normal queue (push, peek, pop, and empty).

Implement the MyQueue class:

void push(int x) Pushes element x to the back of the queue.
int pop() Removes the element from the front of the queue and returns it.
int peek() Returns the element at the front of the queue.
boolean empty() Returns true if the queue is empty, false otherwise.
Notes:

You must use only standard operations of a stack, which means only push to top, peek/pop from top, size, and is empty operations are valid.
Depending on your language, the stack may not be supported natively. You may simulate a stack using a list or deque (double-ended queue) as long as you use only a stack's standard operations.
 

Example 1:

Input
["MyQueue", "push", "push", "peek", "pop", "empty"]
[[], [1], [2], [], [], []]
Output
[null, null, null, 1, 1, false]

Explanation
MyQueue myQueue = new MyQueue();
myQueue.push(1); // queue is: [1]
myQueue.push(2); // queue is: [1, 2] (leftmost is front of the queue)
myQueue.peek(); // return 1
myQueue.pop(); // return 1, queue is [2]
myQueue.empty(); // return false
 

Constraints:

1 <= x <= 9
At most 100 calls will be made to push, pop, peek, and empty.
All the calls to pop and peek are valid.
 

Follow-up: Can you implement the queue such that each operation is amortized O(1) time complexity? In other words, performing n operations will take overall O(n) time even if one of those operations may take longer.
*/
package DSAProblems;
import java.util.Stack;
public class LeetCode232ImplementQueueUsingStack{

class MyQueue {

    Stack<Integer> inputStack;
    Stack<Integer> outputStack;

    public MyQueue() {

        inputStack = new Stack<>();
        outputStack = new Stack<>();
    }

    // Insert element into queue
    public void push(int x) {

        inputStack.push(x);
    }

    // Remove and return front element
    public int pop() {

        moveElements();

        return outputStack.pop();
    }

    // Return front element
    public int peek() {

        moveElements();

        return outputStack.peek();
    }

    // Check whether queue is empty
    public boolean empty() {

        return inputStack.isEmpty() &&
               outputStack.isEmpty();
    }

    // Transfer elements between stacks
    private void moveElements() {

        if (outputStack.isEmpty()) {

            while (!inputStack.isEmpty()) {

                outputStack.push(inputStack.pop());
            }
        }
    }

     public static void main(String[] args) {

       /* MyQueue myQueue = new MyQueue();

        myQueue.push(1);
        myQueue.push(2);

        System.out.println("Peek: " + myQueue.peek());

        System.out.println("Pop: " + myQueue.pop());

        System.out.println("Empty: " + myQueue.empty());*/
    }
    
}
}
