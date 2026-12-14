import java.util.Stack;

public class MyStack{

private int numberOfElement;
private int[] elements;

public MyStack(int stackSize){
    if(stackSize <= 0){
        throw new IllegalArgumentException("STack size should be more than Zero");
    }
    elements = new int[stackSize];
}

    public boolean isEmpty() {
        return numberOfElement == 0;
    }

    public void push(int element){
        if(numberOfElement == elements.length){
            throw new IllegalStateException("EMpty Stack");
        }
        elements[numberOfElement] = element;
        numberOfElement++;

    }

    public int size() {
        return numberOfElement;
    }

    public int pop() {

        if(isEmpty()){
            throw new IllegalStateException("Empty Stack");
        }
        numberOfElement--;
        return elements[numberOfElement];
    }

    public int peek(){
        if (isEmpty()){
            throw new IllegalStateException("Empty Stack");
        }
        return elements[numberOfElement - 1];
    }


}