import java.util.ArrayList;
import java.util.List;

public class EventPlanner {

    private List<String> events = new ArrayList<>();

    public void createEvent(String name) {
        events.add(name);
        System.out.println("Event created: " + name);
    }

    public void showEvents() {
        System.out.println("\nEvents:");
        for (String e : events) {
            System.out.println("- " + e);
        }
    }
}