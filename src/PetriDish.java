public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        this.label = label == null || label.isBlank() ? "dish" : label;
        slots = new Microbe[capacity >= 1 && capacity <= 100 ? capacity : 10];
    }

    public String getLabel() { return label; }

    public int getCount() { return count; }

    public int getTickNumber() { return tickNumber; }

    public int getCapacity() { return slots.length; }

    public boolean add(Microbe m) {
        if (m == null || count >= slots.length) return false;
        slots[count++] = m;
        return true;
    }

    public Microbe get(int index) {
        return index >= 0 && index < count ? slots[index] : null;
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++)
            slots[i].eat(portion);
    }

    public int tick() {
        tickNumber++;
        int before = count;

        for (int i = 0; i < before; i++)
            slots[i].live();

        for (int i = 0; i < before; i++)
            add(slots[i].divide());
        return count - before;
    }

    public int countAlive() {
        int aliveCount = 0;
        for (int i = 0; i < count; i++)
            if (slots[i].isAlive()) aliveCount++;
        return aliveCount;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive() && (best == null || slots[i].getEnergy() > best.getEnergy()))
                best = slots[i];
        }
        return best;
    }

    public double averageEnergy() {
        int aliveCount = 0;
        int totalEnergy = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
                totalEnergy += slots[i].getEnergy();
            }
        }
        return aliveCount == 0 ? 0 : (double) totalEnergy / aliveCount;
    }

    public int removeDead() {
        int oldCount = count;
        count = 0;
        for (int i = 0; i < oldCount; i++)
            if (slots[i].isAlive()) slots[count++] = slots[i];
        for (int i = count; i < oldCount; i++) slots[i] = null;
        return oldCount - count;
    }

    public void printReport() {
        System.out.println(label + " tick " + tickNumber + " | " + countAlive()
                + " alive / " + count + " in dish (capacity " + getCapacity() + ")");
        for (int i = 0; i < count; i++)
            System.out.println("  " + slots[i]);
    }

    @Override
    public String toString() {
        return String.format("%s: %d/%d microbes, %d alive, avg energy %.1f",
                label, count, getCapacity(), countAlive(), averageEnergy());
    }
}