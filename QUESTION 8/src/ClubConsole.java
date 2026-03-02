public class ClubConsole {

    private BudgetLedger ledger;
    private MinutesBook minutesBook;
    private EventPlanner planner;

    // ✅ Constructor that Main is calling
    public ClubConsole(BudgetLedger ledger, MinutesBook minutesBook, EventPlanner planner) {
        this.ledger = ledger;
        this.minutesBook = minutesBook;
        this.planner = planner;
    }

    public void run() {

        System.out.println("=== Club Admin ===");

        // Finance
        ledger.addIncome(5000, "sponsor");

        // Minutes
        minutesBook.add("Discussed annual fest planning");

        // Event
        planner.createEvent("Tech Fest");

        System.out.println("\nTotal Minutes: " + minutesBook.count());
    }
}