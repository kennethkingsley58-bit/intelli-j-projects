import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DiariesTest {

    @Test
    public void testThatDiariesCanBeCreated(){
        Diaries diaries = new Diaries();

        assertEquals(true, diaries != null);

    }

    @Test
    public void testThatDiaryCanBeAddedAndFoundByUsername() {
        Diaries diaries = new Diaries();

        diaries.add("Kingsley", "1234");

        Diary diary = diaries.findByUsername("Kingsley");

        assertEquals("Kingsley", diary.getUsername());
    }

    @Test
    public void testThatNonExistingDiaryReturnsNull() {
        Diaries diaries = new Diaries();

        assertEquals(null, diaries.findByUsername("John"));
    }


    @Test
    public void testThatDiaryCanBeDeleted() {
        Diaries diaries = new Diaries();

        diaries.add("Kingsley", "1234");

        diaries.delete("Kingsley", "1234");

        assertEquals(null, diaries.findByUsername("Kingsley"));
    }

    @Test
    public void testThatNonExistingDiaryCannotBeDeleted() {
        Diaries diaries = new Diaries();

        diaries.delete("John", "1234");

        assertEquals(null, diaries.findByUsername("John"));
    }

    @Test
    public void testThatDiaryCannotBeDeletedWithWrongPassword() {
        Diaries diaries = new Diaries();

        diaries.add("Kingsley", "1234");

        diaries.delete("Kingsley", "wrongPassword");

        assertEquals("Kingsley", diaries.findByUsername("Kingsley").getUsername());
    }

    @Test
    public void testThatMultipleDiariesCanBeAdded() {
        Diaries diaries = new Diaries();

        diaries.add("Kingsley", "1234");
        diaries.add("John", "5678");

        assertEquals("Kingsley", diaries.findByUsername("Kingsley").getUsername());
        assertEquals("John", diaries.findByUsername("John").getUsername());
    }

    @Test
    public void testThatDeletingOneDiaryDoesNotDeleteAnother() {
        Diaries diaries = new Diaries();

        diaries.add("Kingsley", "1234");
        diaries.add("John", "5678");

        diaries.delete("Kingsley", "1234");

        assertEquals("John", diaries.findByUsername("John").getUsername());
    }

    @Test
    public void testThatFindingADiaryDoesNotAffectOtherDiaries() {
        Diaries diaries = new Diaries();

        diaries.add("Kingsley", "1234");
        diaries.add("John", "5678");

        diaries.findByUsername("Kingsley");

        assertEquals("John", diaries.findByUsername("John").getUsername());
    }

    @Test
    public void testThatDuplicateUsernamesCannotBeAdded() {
        Diaries diaries = new Diaries();

        diaries.add("Kingsley", "1234");
        diaries.add("Kingsley", "5678");

        assertEquals(1, diaries.getNumberOfDiaries());
    }

    @Test
    public void testThatWrongPasswordDoesNotDeleteAnyDiary() {
        Diaries diaries = new Diaries();

        diaries.add("Kingsley", "1234");
        diaries.add("John", "5678");

        diaries.delete("Kingsley", "wrongPassword");

        assertEquals(2, diaries.getNumberOfDiaries());
    }

    @Test
    public void testThatUsernameSearchIsCaseSensitive() {
        Diaries diaries = new Diaries();

        diaries.add("Kingsley", "1234");

        assertEquals(null, diaries.findByUsername("kingsley"));
    }

    @Test
    public void testThatDiaryCannotBeDeletedWithWrongUsername() {
        Diaries diaries = new Diaries();

        diaries.add("Kingsley", "1234");

        diaries.delete("John", "1234");

        assertEquals("Kingsley", diaries.findByUsername("Kingsley").getUsername());
    }




    }

