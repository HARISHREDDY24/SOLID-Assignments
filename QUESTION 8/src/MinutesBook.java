import java.util.ArrayList;
import java.util.List;

public class MinutesBook implements MinutesOperations {

    private List<String> minutes = new ArrayList<>();

    @Override
    public void add(String text) {
        minutes.add(text);
        System.out.println("Minutes added: " + text);
    }

    @Override
    public void show() {
        System.out.println("\nMeeting Minutes:");
        for (String m : minutes) {
            System.out.println("- " + m);
        }
    }

    @Override
    public int count() {
        return minutes.size();
    }
}