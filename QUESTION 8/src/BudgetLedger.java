public class BudgetLedger {

    private int balance = 0;

    public void addIncome(int amount, String source) {
        balance += amount;
        System.out.println("Ledger: +" + amount + " (" + source + ")");
    }

    public void addExpense(int amount, String reason) {
        balance -= amount;
        System.out.println("Ledger: -" + amount + " (" + reason + ")");
    }

    public int getBalance() {
        return balance;
    }
}