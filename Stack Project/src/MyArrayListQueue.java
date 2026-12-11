import java.util.ArrayList;

 public class MyArrayListQueue{

    private ArrayList<Integer> elements;
    private int numberOfElements;
    private int capacity;

    public MyArrayListQueue(int queueSize){
        if (queueSize <= 0) {
            throw new IllegalArgumentException("Queue size must be greater than zero");
        }

        elements = new ArrayList<>();
        capacity = queueSize;
    }


     public boolean isEmpty(){
         return numberOfElements == 0;
     }

     public void enqueue(int element){
         if (numberOfElements == capacity){
             throw new IllegalStateException("Queue is full");
         }
         elements.add(element);
         numberOfElements++;
     }

     public int size(){
         return numberOfElements;
     }

     public int dequeue(){
         if (isEmpty()){
             throw new IllegalStateException("Queue is empty");
         }
         numberOfElements--;

         return elements.remove(0);
     }

     public int peek(){
         if (isEmpty()){
             throw new IllegalStateException("Queue is empty");
         }
         return elements.get(0);
     }


 }