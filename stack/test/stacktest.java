package stack;

import org.junit.Test;

public class stacktest {


import org.testng.annotations.Test;

import static org.testng.AssertJUnit.*;

        @Test
        public void testMyStack_IsEmptyTest() {
            MyStack mystack = new MyStack();

            assertTrue(mystack.isEmpty());
        }

        @Test
        public void testMyStack_IsNotEmptyTest() {
            MyStack mystack = new MyStack();

            mystack.push("sugar");

            assertFalse(mystack.isEmpty());
        }

        @Test
        public void testMyStack_PushTest() {
            MyStack mystack = new MyStack();

            mystack.push("sugar");

            assertEquals("sugar", mystack.peek());
        }

        @Test
        public void testMyStack_PopTest() {
            MyStack mystack = new MyStack();

            mystack.push("sugar");

            String result = mystack.pop();

            assertEquals("sugar", result);
            assertTrue(mystack.isEmpty());
        }

        @Test
        public void testMyStack_PeekTest() {
            MyStack mystack = new MyStack();

            mystack.push("sugar");

            assertEquals("sugar", mystack.peek());

            assertFalse(mystack.isEmpty());
        }

        @Test
        public void testMyStack_IsFullTest() {
            MyStack mystack = new MyStack(3);

            mystack.push("sugar");
            mystack.push("salt");
            mystack.push("honey");

            assertTrue(mystack.isFull());
        }

        @Test
        public void testMyStack_IsNotFullTest() {
            MyStack mystack = new MyStack(3);

            mystack.push("sugar");

            assertFalse(mystack.isFull());
        }

        @Test
        public void testMyStack_PopRemovesLastAddedItemTest() {
            MyStack mystack = new MyStack();

            mystack.push("sugar");
            mystack.push("honey");

            assertEquals("honey", mystack.pop());
            assertEquals("sugar", mystack.pop());
        }

        @Test
        public void testMyStack_PeekReturnsLastAddedItemTest() {
            MyStack mystack = new MyStack();

            mystack.push("sugar");
            mystack.push("honey");

            assertEquals("honey", mystack.peek());
        }

        @Test
        public void testMyStack_SizeTest() {
            MyStack mystack = new MyStack();

            mystack.push("sugar");
            mystack.push("honey");

            assertEquals(2, mystack.size());
        }
    }
}
