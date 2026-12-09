package Generics;

public class StackGenerics<T> {
    private int top = -1;
    private final Object[] values;

    public StackGenerics(int sizeOfStack) {
        if (sizeOfStack < 0) {
            throw new IllegalArgumentException("Stack size cannot be negative");
        }
        this.values = new Object[sizeOfStack];
    }

    public void push(T value) {
        if (top == values.length - 1) {
            throw new IllegalStateException("Stack is full");
        }
        values[++top] = value;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (top == -1) {
            throw new IllegalStateException("Stack is empty");
        }
        return (T) values[top];
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (top == -1) {
            throw new IllegalStateException("Stack is empty");
        }
        T value = (T) values[top];
        values[top--] = null;
        return value;
        s.top--;
        return this.values[index];
    }
}
