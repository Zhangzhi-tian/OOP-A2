// VisitorComparator.java (Implements Comparator for sorting)
import java.util.Comparator;

public class VisitorComparator implements Comparator<Visitor> {
    // Sort by age (ascending) + ticket price (descending) (uses 2 instance variables)
    @Override
    public int compare(Visitor v1, Visitor v2) {
        // First compare by age
        int ageCompare = Integer.compare(v1.getAge(), v2.getAge());
        if (ageCompare != 0) {
            return ageCompare;
        }
        // If ages are equal, compare by ticket price (descending)
        return Double.compare(v2.getTicketPrice(), v1.getTicketPrice());
    }
}