public class Main {

    public static void main(String[] args) {

        BudgetLedger ledger = new BudgetLedger();
        MinutesBook minutes = new MinutesBook();
        EventPlanner planner = new EventPlanner();

        ClubConsole console = new ClubConsole(ledger, minutes, planner);

        console.run();
    }
}