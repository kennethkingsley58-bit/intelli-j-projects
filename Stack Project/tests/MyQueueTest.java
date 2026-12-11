import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyQueueTest {

    MyQueue myQueue;

    @BeforeEach
    void setUp() {
        myQueue = new MyQueue(5);
    }

    @Test
    public void testThatTheQueueIsEmpty() {
        assertTrue(myQueue.isEmpty());
    }

    @Test
    public void testThatTheQueueIsNotEmpty() {
        myQueue.enqueue(10);

        assertFalse(myQueue.isEmpty());
    }

    @Test
    public void testAddingMultipleElements() {
        myQueue.enqueue(10);
        myQueue.enqueue(20);
        myQueue.enqueue(30);

        assertFalse(myQueue.isEmpty());
        assertEquals(3, myQueue.size());
    }

    @Test
    public void testDequeueRemovesFirstElement() {
        myQueue.enqueue(10);
        myQueue.enqueue(20);
        myQueue.enqueue(30);

        int removedElement = myQueue.dequeue();

        assertEquals(10, removedElement);
        assertEquals(2, myQueue.size());
    }

    @Test
    public void testDequeueOnEmptyQueue() {
        assertThrows(IllegalStateException.class, () -> myQueue.dequeue());
    }


    @Test
    public void testPeekReturnsFirstElement() {
        myQueue.enqueue(10);
        myQueue.enqueue(20);
        myQueue.enqueue(30);

        assertEquals(10, myQueue.peek());
        assertEquals(3, myQueue.size());
    }

    @Test
    public void testPeekOnEmptyQueue() {
        assertThrows(IllegalStateException.class, () -> myQueue.peek());
    }

    @Test
    public void testEnqueueWhenQueueIsFull() {
        myQueue.enqueue(10);
        myQueue.enqueue(20);
        myQueue.enqueue(30);
        myQueue.enqueue(40);
        myQueue.enqueue(50);

        assertThrows(IllegalStateException.class, () -> myQueue.enqueue(60));

        assertEquals(5, myQueue.size());
    }

    @Test
    public void testDequeueAllElements() {
        myQueue.enqueue(10);
        myQueue.enqueue(20);
        myQueue.enqueue(30);

        myQueue.dequeue();
        myQueue.dequeue();
        myQueue.dequeue();

        assertTrue(myQueue.isEmpty());
        assertEquals(0, myQueue.size());
    }

    @Test
    public void testQueueFollowsFIFOOrder() {
        myQueue.enqueue(10);
        myQueue.enqueue(20);
        myQueue.enqueue(30);

        assertEquals(10, myQueue.dequeue());
        assertEquals(20, myQueue.dequeue());
        assertEquals(30, myQueue.dequeue());

        assertTrue(myQueue.isEmpty());
    }

    @Test
    public void testEnqueueAfterDequeue() {
        myQueue.enqueue(10);
        myQueue.enqueue(20);
        myQueue.enqueue(30);

        myQueue.dequeue();

        myQueue.enqueue(40);

        assertEquals(3, myQueue.size());
        assertEquals(20, myQueue.peek());
        assertEquals(20, myQueue.dequeue());
        assertEquals(30, myQueue.dequeue());
        assertEquals(40, myQueue.dequeue());

        assertTrue(myQueue.isEmpty());
    }

    @Test
    public void testDequeuePreservesRemainingElements() {
        myQueue.enqueue(10);
        myQueue.enqueue(20);
        myQueue.enqueue(30);
        myQueue.enqueue(40);

        myQueue.dequeue();

        assertEquals(20, myQueue.peek());
        assertEquals(3, myQueue.size());

        assertEquals(20, myQueue.dequeue());
        assertEquals(30, myQueue.dequeue());
        assertEquals(40, myQueue.dequeue());

        assertTrue(myQueue.isEmpty());
    }

    @Test
    public void testQueueAllowsDuplicateElements() {
        myQueue.enqueue(10);
        myQueue.enqueue(20);
        myQueue.enqueue(10);

        assertEquals(3, myQueue.size());

        assertEquals(10, myQueue.dequeue());
        assertEquals(20, myQueue.dequeue());
        assertEquals(10, myQueue.dequeue());

        assertTrue(myQueue.isEmpty());
    }

    @Test
    public void testQueueAcceptsZeroAndNegativeNumbers() {
        myQueue.enqueue(0);
        myQueue.enqueue(-10);
        myQueue.enqueue(-20);

        assertEquals(3, myQueue.size());

        assertEquals(0, myQueue.dequeue());
        assertEquals(-10, myQueue.dequeue());
        assertEquals(-20, myQueue.dequeue());

        assertTrue(myQueue.isEmpty());
    }

    @Test
    public void testQueueRejectsZeroCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new MyQueue(0));
    }































}
