import java.util.ArrayList;
import java.util.List;

public class Diaries{

    private List<Diary> diaries;

    public Diaries() {
        diaries = new ArrayList<>();
    }

    public void add(String username, String password) {
        if (findByUsername(username) != null) {
            return;
        }
        Diary diary = new Diary(username, password);
        diaries.add(diary);
    }

    public Diary findByUsername(String username) {
        for (Diary diary : diaries) {
            if (diary.getUsername().equals(username)) {
                return diary;
            }
        }
        return null;
    }

    public void delete(String username, String password) {
        for (int index = 0; index < diaries.size(); index++) {
            Diary diary = diaries.get(index);
            if (diary.getUsername().equals(username)
                    && diary.getPassword().equals(password)) {
                diaries.remove(index);
                return;
            }
        }
    }

    public int getNumberOfDiaries() {
        return diaries.size();
    }
}