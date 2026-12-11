import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DiaryTest {

    @Test
    public void testThatDiaryCanBeCreatedWithUsernameAndPassword() {
        Diary diary = new Diary("Kingsley", "1234");

        assertEquals("Kingsley", diary.getUsername());
        assertEquals("1234", diary.getPassword());
    }


    @Test
    public void testThatDiaryCanBeLocked() {
        Diary diary = new Diary("Kingsley", "1234");

        diary.lockDiary();

        assertEquals(true, diary.isLocked());
    }

    @Test
    public void testThatNewDiaryIsUnlockedByDefault() {
        Diary diary = new Diary("Kingsley", "1234");

        assertEquals(false, diary.isLocked());
    }

    @Test
    public void testThatDiaryCanBeUnlocked() {
        Diary diary = new Diary("Kingsley", "1234");

        diary.lockDiary();
        diary.unlockDiary();

        assertEquals(false, diary.isLocked());
    }

    @Test
    public void testThatDiaryCanCreateAnEntry() {
        Diary diary = new Diary("Kingsley", "1234");

        diary.createEntry("My First Day", "Today was awesome");

        assertEquals(1, diary.getNumberOfEntries());
    }

    @Test
    public void testThatDiaryCanDeleteAnEntry() {
        Diary diary = new Diary("Kingsley", "1234");

        diary.createEntry("My First Day", "Today was awesome");

        diary.deleteEntry(1);

        assertEquals(0, diary.getNumberOfEntries());
    }

    @Test
    public void testThatDiaryCanFindAnEntryById() {
        Diary diary = new Diary("Kingsley", "1234");

        diary.createEntry("My First Day", "Today was awesome");

        Entry entry = diary.findEntryById(1);

        assertEquals("My First Day", entry.getTitle());
    }

    @Test
    public void testThatDiaryCanUpdateAnEntry() {
        Diary diary = new Diary("Kingsley", "1234");

        diary.createEntry("My First Day", "Today was awesome");

        diary.updateEntry(1, "My New Day", "Today was wonderful");

        Entry entry = diary.findEntryById(1);

        assertEquals("My New Day", entry.getTitle());
        assertEquals("Today was wonderful", entry.getBody());
    }

}