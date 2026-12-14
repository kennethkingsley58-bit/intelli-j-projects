import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertTrue;
public class MyStackTest{

    MyStack myStack;


    @BeforeEach
    void setUp(){
        myStack = new MyStack(5);
    }



    @Test
    public void testThatTheStackIsEmpty(){
        assertTrue(myStack.isEmpty());

    }

    @Test
    public void testThatTheStackIsNotEmpty() {
        myStack.push(10);

        assertFalse(myStack.isEmpty());
    }

    @Test
    public void testPushingMultipleElements() {
        myStack.push(10);
        myStack.push(20);
        myStack.push(30);

        assertFalse(myStack.isEmpty());
    }

    @Test
    public void testPopRemovesTopElement() {
        myStack.push(10);
        myStack.push(20);
        myStack.push(30);

        int removedElement = myStack.pop();

        assertEquals(30, removedElement);
        assertEquals(2, myStack.size());
    }

    @Test
    public void testPopOnEmptyStack() {
        assertThrows(IllegalStateException.class, () -> myStack.pop());
    }

    @Test
    public void testPeekReturnsTopElement() {
        myStack.push(10);
        myStack.push(20);
        myStack.push(30);

        assertEquals(30, myStack.peek());
        assertEquals(3, myStack.size());
    }

    @Test
    public void testPeekOnEmptyStack() {
        assertThrows(IllegalStateException.class, () -> myStack.peek());
    }

    @Test
    public void testPushWhenStackIsFull() {
        myStack.push(10);
        myStack.push(20);
        myStack.push(30);
        myStack.push(40);
        myStack.push(50);

        assertThrows(IllegalStateException.class, () -> myStack.push(60));

        assertEquals(5, myStack.size());
    }

    @Test
    public void testCanPushAfterPoppingFromFullStack() {
        myStack.push(10);
        myStack.push(20);
        myStack.push(30);
        myStack.push(40);
        myStack.push(50);

        myStack.pop();
        myStack.push(60);

        assertEquals(5, myStack.size());
        assertEquals(60, myStack.peek());
    }

    @Test
    public void testPoppingLastElementMakesStackEmpty() {
        myStack.push(100);

        myStack.pop();

        assertTrue(myStack.isEmpty());
        assertEquals(0, myStack.size());
    }


    @Test
    public void testStackFollowsLIFOOrder() {
        myStack.push(10);
        myStack.push(20);
        myStack.push(30);

        assertEquals(30, myStack.pop());
        assertEquals(20, myStack.pop());
        assertEquals(10, myStack.pop());

        assertTrue(myStack.isEmpty());
    }

    @Test
    public void testStackAllowsDuplicateElements() {
        myStack.push(10);
        myStack.push(20);
        myStack.push(10);

        assertEquals(3, myStack.size());
        assertEquals(10, myStack.pop());
        assertEquals(20, myStack.pop());
        assertEquals(10, myStack.pop());
        assertTrue(myStack.isEmpty());
    }

    @Test
    public void testStackAcceptsZeroAndNegativeNumbers() {
        myStack.push(0);
        myStack.push(-10);
        myStack.push(-20);

        assertEquals(3, myStack.size());
        assertEquals(-20, myStack.pop());
        assertEquals(-10, myStack.pop());
        assertEquals(0, myStack.pop());
        assertTrue(myStack.isEmpty());
    }

    @Test
    public void testMultiplePeekCallsDoNotRemoveElements() {
        myStack.push(10);
        myStack.push(20);
        myStack.push(30);

        assertEquals(30, myStack.peek());
        assertEquals(30, myStack.peek());
        assertEquals(30, myStack.peek());

        assertEquals(3, myStack.size());
    }

    @Test
    public void testStackAcceptsMaximumInteger() {
        myStack.push(Integer.MAX_VALUE);

        assertEquals(Integer.MAX_VALUE, myStack.peek());
        assertEquals(Integer.MAX_VALUE, myStack.pop());
        assertTrue(myStack.isEmpty());
    }

    @Test
    public void testStackAcceptsMinimumInteger() {
        myStack.push(Integer.MIN_VALUE);

        assertEquals(Integer.MIN_VALUE, myStack.peek());
        assertEquals(Integer.MIN_VALUE, myStack.pop());
        assertTrue(myStack.isEmpty());
    }

    @Test
    public void testStackSizeChangesCorrectly() {
        myStack.push(10);
        assertEquals(1, myStack.size());

        myStack.push(20);
        assertEquals(2, myStack.size());

        myStack.pop();
        assertEquals(1, myStack.size());

        myStack.push(30);
        assertEquals(2, myStack.size());

        myStack.pop();
        assertEquals(1, myStack.size());
    }

    @Test
    public void testPoppingDoesNotAffectRemainingElements() {
        myStack.push(10);
        myStack.push(20);
        myStack.push(30);

        myStack.pop();

        assertEquals(20, myStack.peek());
        assertEquals(2, myStack.size());

        assertEquals(20, myStack.pop());
        assertEquals(10, myStack.pop());

        assertTrue(myStack.isEmpty());
    }

    @Test
    public void testStackRejectsZeroCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new MyStack(0));
    }

    @Test
    public void testStackRejectsNegativeCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new MyStack(-5));
    }
}
