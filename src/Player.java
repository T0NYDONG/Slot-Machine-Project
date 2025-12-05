public class Player {

    private int balance;
    private int totalMatches;
    private int totalSpins;

    public Player(int startingBalance) {
        this.balance = startingBalance;
        this.totalMatches = 0;
        this.totalSpins = 0;
    }


    public int getBalance() {
        return balance;
    }

    public int getMatches() {
        return totalMatches;
    }

    public void addBalance(int amount) {
        balance += amount;
    }

    public void addMatches(int amount) {
        totalMatches += amount;
    }

    public int getSpins() {
        return totalSpins;
    }
}
