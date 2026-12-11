import java.util.HashSet;

public class MYSet {

    private HashSet<Integer> elements;

    public MYSet() {
        elements = new HashSet<>();
    }

    public int size() {
        return elements.size();
    }

    public void add(int number) {
        elements.add(number);
    }


    public boolean contains(int number) {
        return elements.contains(number);
    }


    public void remove(int number) {
        elements.remove(number);
    }

    public void clear() {
        elements.clear();
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }
}
