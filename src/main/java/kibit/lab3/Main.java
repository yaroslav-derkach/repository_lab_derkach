package kibit.lab3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new User(1, "Alice", 90));
        users.add(new User(2, "Bob", 75));
        users.add(new User(1, "Charlie", 80)); // дубль id
        users.add(new User(3, "Diana", 85));
        users.add(new User(4, "Eve", 70));

        System.out.println("Список користувачів:");
        for (User u : users) System.out.println(u);

        Collections.sort(users, new ScoreComparator());
        System.out.println("\nСписок після сортування за score:");
        for (User u : users) System.out.println(u);

        HashSet<User> uniqueUsers = new HashSet<>(users);
        System.out.println("\nHashSet унікальних користувачів:");
        for (User u : uniqueUsers) System.out.println(u);
    }
}
