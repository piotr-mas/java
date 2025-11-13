package queue;

import java.util.Stack;

public class QueueUsingTwoStacks<T> {
    private Stack<T> inputStack;
    private Stack<T> outputStack;
    public QueueUsingTwoStacks() {
        inputStack = new Stack<>();
        outputStack = new Stack<>();
    }

    public void addingElementToQueue(T element) {
        inputStack.push(element);
    }

    public T removeFromQueue() {
        if (outputStack.isEmpty()) {
            if (inputStack.isEmpty()) {
                throw new IllegalStateException("Queue is empty");
            }
            while (!inputStack.isEmpty()) {
                outputStack.push(inputStack.pop());
            }
        }
        return outputStack.pop();
    }

    public T returnFirstElement() {
         if (outputStack.isEmpty()) {
             if (inputStack.isEmpty()) {
                 throw new IllegalStateException("Queue is empty");
             }
             while (!inputStack.isEmpty()) {
                 outputStack.push(inputStack.pop());
             }
         }
         return outputStack.peek();
    }

    public boolean isEmpty() {
        return inputStack.isEmpty() && outputStack.isEmpty();
    }

    public int size() {
        return inputStack.size() + outputStack.size();
    }
}
