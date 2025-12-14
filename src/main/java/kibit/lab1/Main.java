package kibit.lab1;

import java.util.Date;


public class Main {
    public static void main(String[] args) {
    Owner owner = new Owner("Yaroslav", "Derkach", new Date());
    Animal animal = new Animal("Oskar", AnimalType.Cat, owner);

    animal.addVisit(new Visit("Vaccination", 500, new Date()));
    animal.addVisit(new Visit("Checkup", 300, new Date()));

    animal.printFullInfo();
    System.out.println();
    animal.printShortInfo();
}
}
