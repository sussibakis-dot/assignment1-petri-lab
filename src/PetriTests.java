public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Microbe m1 = new Microbe("Alpha", "E.coli", 60, 2.0);
        check("Normal constructor sets fields", m1.getName().equals("Alpha") && m1.getEnergy() == 60 && m1.getSize() == 2.0);

        m1.eat(15);
        check("Normal eat increases energy", m1.getEnergy() == 75);

        m1.eat(10); // energy becomes 85
        Microbe d1 = m1.divide();
        check("Normal division splits energy and increments gen",
                d1 != null && m1.getEnergy() == 42 && d1.getEnergy() == 42 && d1.getGeneration() == 2);

        PetriDish dish = new PetriDish("Lab", 5);
        dish.add(m1);
        dish.add(d1);
        check("Normal dish add and count", dish.getCount() == 2 && dish.countAlive() == 2);

        // Boundary cases
        Microbe zeroEnergy = new Microbe("Zero", "E.coli", 0, 0.5);
        check("Boundary 0 energy stays alive initially", zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);

        zeroEnergy.live();
        check("Boundary live at 0 energy kills microbe", !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);

        Microbe exactDivide = new Microbe("Exact", "E.coli", 80, 10.0);
        check("Boundary energy 80 can divide and max size 10.0", exactDivide.canDivide() && exactDivide.getSize() == 10.0);

        exactDivide.eat(50);
        check("Boundary eat caps at 100", exactDivide.getEnergy() == 100);

        exactDivide.eat(Integer.MAX_VALUE);
        check("Boundary huge food does not overflow", exactDivide.getEnergy() == 100);

        // Invalid cases
        Microbe invalid = new Microbe("   ", null, -50, Double.NaN);
        check("Invalid constructor defaults applied",
                invalid.getName().equals("microbe") && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50 && invalid.getSize() == 1.0);

        check("Invalid setName blank rejected", !invalid.setName("  ") && invalid.getName().equals("microbe"));
        check("Invalid setSize out of range rejected", !invalid.setSize(10.5) && invalid.getSize() == 1.0);
        check("Invalid eat negative food rejected", !invalid.eat(-10) && invalid.getEnergy() == 50);

        PetriDish badDish = new PetriDish("", 0);
        check("Invalid dish capacity defaults to 10", badDish.getLabel().equals("dish") && badDish.getCapacity() == 10);
        check("Invalid add null rejected", !badDish.add(null) && badDish.getCount() == 0);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}