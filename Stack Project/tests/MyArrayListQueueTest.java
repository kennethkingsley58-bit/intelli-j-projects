import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyArrayListQueueTest{

    MyArrayListQueue myQueue;

    @BeforeEach
    void setUp(){
        myQueue = new MyArrayListQueue(5);
    }

    @Test
    public void testThatTheQueueIsEmpty(){
        assertTrue(myQueue.isEmpty());
    }

    @Test
    public void testThatTheQueueIsNotEmpty(){
        myQueue.enqueue(10);

        assertFalse(myQueue.isEmpty());
    }

    @Test
    public void testAddingMultipleElements(){
        myQueue.enqueue(10);
        myQueue.enqueue(20);
        myQueue.enqueue(30);

        assertFalse(myQueue.isEmpty());
        assertEquals(3, myQueue.size());
    }

    @Test
    public void testDequeueRemovesFirstElement(){
        myQueue.enqueue(10);
        myQueue.enqueue(20);
        myQueue.enqueue(30);

        int removedElement = myQueue.dequeue();

        assertEquals(10, removedElement);
        assertEquals(2, myQueue.size());
    }

    @Test
    public void testDequeueOnEmptyQueue(){
        assertThrows(IllegalStateException.class, () -> myQueue.dequeue());
    }

    @Test
    public void testPeekReturnsFirstElement(){
        myQueue.enqueue(10);
        myQueue.enqueue(20);
        myQueue.enqueue(30);

        assertEquals(10, myQueue.peek());
        assertEquals(3, myQueue.size());
    }

}