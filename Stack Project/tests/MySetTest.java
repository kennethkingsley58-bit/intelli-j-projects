
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MySetTest {

    @Test
    public void testThatSetIsEmptyWhenCreated() {
        MYSet numbers = new MYSet();

        assertEquals(0, numbers.size());
    }


    @Test
    public void testThatAddingAnElementIncreasesSetSize() {
        MYSet numbers = new MYSet();

        numbers.add(10);

        assertEquals(1, numbers.size());
    }

    @Test
    public void testThatSetDoesNotAcceptDuplicates() {
        MYSet numbers = new MYSet();

        numbers.add(10);
        numbers.add(20);
        numbers.add(10);

        assertEquals(2, numbers.size());
    }


    @Test
    public void testThatSetCanCheckIfElementExists() {
        MYSet numbers = new MYSet();

        numbers.add(10);
        numbers.add(20);

        assertTrue(numbers.contains(10));
        assertFalse(numbers.contains(30));
    }


    @Test
    public void testThatElementCanBeRemoved() {
        MYSet numbers = new MYSet();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        numbers.remove(20);

        assertEquals(2, numbers.size());
        assertFalse(numbers.contains(20));
    }


    @Test
    public void testThatClearRemovesAllElements() {
        MYSet numbers = new MYSet();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        numbers.clear();

        assertEquals(0, numbers.size());
        assertTrue(numbers.isEmpty());
    }


    @Test
    public void testThatRemovingNonExistingElementDoesNotChangeSet() {
        MYSet numbers = new MYSet();

        numbers.add(10);
        numbers.add(20);

        numbers.remove(30);

        assertEquals(2, numbers.size());
        assertTrue(numbers.contains(10));
        assertTrue(numbers.contains(20));
    }


    @Test
    public void testThatAddingDuplicateDoesNotChangeExistingElements() {
        MYSet numbers = new MYSet();

        numbers.add(10);
        numbers.add(20);

        numbers.add(10);

        assertEquals(2, numbers.size());
        assertTrue(numbers.contains(10));
        assertTrue(numbers.contains(20));
    }



}