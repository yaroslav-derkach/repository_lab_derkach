package kibit.lab3;

import java.util.Comparator;

public class ScoreComparator implements Comparator<User> {
    @Override
    public int compare(User u1, User u2) {
        return Integer.compare(u2.getScore(), u1.getScore());
    }
}
