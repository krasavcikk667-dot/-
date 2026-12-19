package library;

public class Member {
    private static int count;
    private String name;
    private int loanCount;
    private boolean active;

    public Member() {
        this("Unknown", 0, true);
    }

    public Member(String name, int loanCount, boolean active) {
        this.setName(name);
        this.setLoanCount(loanCount);
        this.setActive(active);
        count++;
    }

    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }

    public int getLoanCount() { return this.loanCount; }
    public void setLoanCount(int loanCount) { this.loanCount = Math.max(0, loanCount); }

    public boolean isActive() { return this.active; }
    public void setActive(boolean active) { this.active = active; }

    public static int getCount() { return count; }

    public boolean canBorrow() { return active && loanCount < 5; }
    public boolean addLoan() { if (!canBorrow()) return false; loanCount++; return true; }
}
