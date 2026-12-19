package library;

public class Shelf {
    private static int count;
    private String section;
    private int capacity;
    private int occupied;

    public Shelf() {
        this("Unknown", 0, 0);
    }

    public Shelf(String section, int capacity, int occupied) {
        this.setSection(section);
        this.setCapacity(capacity);
        this.setOccupied(occupied);
        count++;
    }

    public String getSection() { return this.section; }
    public void setSection(String section) { this.section = section; }

    public int getCapacity() { return this.capacity; }
    public void setCapacity(int capacity) { this.capacity = Math.max(this.occupied, capacity); }

    public int getOccupied() { return this.occupied; }
    public void setOccupied(int occupied) { this.occupied = Math.min(this.capacity, Math.max(0, occupied)); }

    public static int getCount() { return count; }

    public int freeSpace() { return capacity - occupied; }
    public boolean reserveSpace() { if (freeSpace() <= 0) return false; occupied++; return true; }
}

