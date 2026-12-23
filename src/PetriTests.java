public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) passed++;
        else failed++;
        System.out.println((condition ? "PASS  " : "FAIL  ") + name);
    }

    public static void main(String[] args) {
        // for normal cases
        Microbe m1 = new Microbe("Alpha", "E.coli", 60, 2.0);
        check("Constructor", m1.getName().equals("Alpha") && m1.getEnergy() == 60 && m1.getSize() == 2.0);

        m1.eat(15);
        check("Eating", m1.getEnergy() == 75);

        m1.eat(10); // energy becomes 85
        Microbe d1 = m1.divide();
        check("Division",
                d1 != null && m1.getEnergy() == 42 && d1.getEnergy() == 42 && d1.getGeneration() == 2);

        PetriDish dish = new PetriDish("Lab", 5);
        dish.add(m1);
        dish.add(d1);
        check("Dish count", dish.getCount() == 2 && dish.countAlive() == 2);

        // boundary cases
        Microbe zeroEnergy = new Microbe("Zero", "E.coli", 0, 0.5);
        check("Zero energy", zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);

        zeroEnergy.live();
        check("Death", !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);

        Microbe exactDivide = new Microbe("Exact", "E.coli", 80, 10.0);
        check("Division boundary", exactDivide.canDivide() && exactDivide.getSize() == 10.0);

        exactDivide.eat(50);
        check("Energy limit", exactDivide.getEnergy() == 100);

        exactDivide.eat(Integer.MAX_VALUE);
        check("Huge food", exactDivide.getEnergy() == 100);

        // invalid cases
        Microbe invalid = new Microbe("   ", null, -50, Double.NaN);
        check("Default values",
                invalid.getName().equals("microbe") && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50 && invalid.getSize() == 1.0);

        check("Invalid name", !invalid.setName("  ") && invalid.getName().equals("microbe"));
        check("Invalid size", !invalid.setSize(10.5) && invalid.getSize() == 1.0);
        check("Invalid food", !invalid.eat(-10) && invalid.getEnergy() == 50);

        PetriDish badDish = new PetriDish("", 0);
        check("Default capacity", badDish.getLabel().equals("dish") && badDish.getCapacity() == 10);
        check("Null microbe", !badDish.add(null) && badDish.getCount() == 0);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}