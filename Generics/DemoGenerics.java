
package Generics;

public class DemoGenerics {

    public static void main(String[] args) {

        // Integer Stack
        StackGenerics<Integer> myStack = new StackGenerics<>(10);

        myStack.push(5);
        myStack.push(6);

        Integer a = myStack.peek();

        System.out.println(myStack.peek());
        System.out.println(a);

        // String Stack
        StackGenerics<String> myStackStr = new StackGenerics<>(10);

        myStackStr.push("algo");

        System.out.println(myStackStr.peek());

        // Generic Box
        Box<Integer> myBox = new Box<>(10);

        myBox.set(10);

        System.out.println(myBox.get());

        // Generic Pair
        Pair<String, Integer> myPair = new Pair<>("algo", 365);

        System.out.println(myPair.toString());
    }
}
