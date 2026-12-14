import java.util.ArrayList;

public class Diary{

    private String username;
    private String password;
    private boolean isLocked;
    private ArrayList<Entry> entries = new ArrayList<>();



    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public boolean lockDiary(){
        isLocked = true;
        return isLocked;

    }

    public boolean unlockDiary() {
        isLocked = false;
        return isLocked;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void createEntry(String title, String body){
        int id = entries.size() + 1;
        Entry entry = new Entry(id, title, body);
        entries.add(entry);
    }

    public int getNumberOfEntries() {
        return entries.size();
    }

    public void deleteEntry(int id) {
        for (Entry entry : entries) {
            if (entry.getId() == id) {
                entries.remove(entry);
                break;
            }
        }
    }

    public Entry findEntryById(int id) {
        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }
        return null;
    }

    public void updateEntry(int id, String title, String body) {
        Entry entry = findEntryById(id);
        if (entry != null) {
            entry.setTitle(title);
            entry.setBody(body);
        }
    }



}