public class MyQueue {

        private int[] elements;
        private int numberOfElements;

        public MyQueue(int queueSize){
            if(queueSize <= 0){
                throw new IllegalArgumentException("Let the Queue size be more than zero");
            }
            elements = new int[queueSize];
        }

    public boolean isEmpty(){
        return numberOfElements == 0;
    }

    public void enqueue(int element){
            if(numberOfElements == elements.length){
                throw new IllegalStateException("The Queue is Full");
            }
            elements[numberOfElements] = element;
            numberOfElements++;
        
    }

    public int size(){
        return numberOfElements;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        int removedElement = elements[0];
             for (int count = 0; count < numberOfElements - 1; count++){
                elements[count] = elements[count + 1];
                }
        numberOfElements--;
        return removedElement;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        return elements[0];
    }

}

