package kibit.lab1;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // Звичайний Owner
        Owner owner1 = new Owner("Yaroslav", "Derkach", new Date());
        Animal animal1 = new Animal("Oskar", AnimalType.Cat, owner1);
        animal1.addVisit(new Visit("Vaccination", 500, new Date()));
        animal1.addVisit(new Visit("Checkup", 300, new Date()));

        // IndividualOwner
        IndividualOwner owner2 = new IndividualOwner("Simon", "Petlura", new Date(), "AB123456", "Kyiv, Independent square");
        Animal animal2 = new Animal("Saimon", AnimalType.dog, owner2);
        animal2.addVisit(new Visit("Grooming", 400, new Date()));

        // OrganizationOwner
        OrganizationOwner owner3 = new OrganizationOwner("Shelter", "Zoo", new Date(), "Happy Paws Shelter", "Lera");
        Animal animal3 = new Animal("Tweety", AnimalType.bird, owner3);
        animal3.addVisit(new Visit("Checkup", 200, new Date()));

        // Вивід
        System.out.println(animal1);
        System.out.println(animal2);
        System.out.println(animal3);
    }
}
