public class Main {
    public static void main(String[] args) {
        Microbe invalidMicrobe = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input microbe: " + invalidMicrobe);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);

        dish.add(new Microbe("Maksat", "E.coli", 75, 1.0));
        dish.add(new Microbe("Tiny", "E.coli", 60, 0.5));
        dish.add(new Microbe("Tank", "Bacillus", 40, 4.0));
        dish.add(new Microbe("Flash", "E.coli", 85, 1.2));
        dish.add(new Microbe("Heavy", "Bacillus", 30, 5.0));
        dish.add(invalidMicrobe);

        dish.printReport();
        System.out.println();

        for (int i = 1; i <= 8; i++) {
            if (i <= 2) {
                dish.feedAll(20);
            }
            int born = dish.tick();
            int removed = dish.removeDead();
            System.out.println("--- Step " + i + " (born: " + born + ", removed: " + removed + ") ---");
            dish.printReport();
            System.out.println();
        }

        System.out.println("Final Dish: " + dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}