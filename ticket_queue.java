import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * A fictional help-desk queue: first in, first out, holding at most CAPACITY tickets.
 * This class contains ONE planted bug. Write checks in self_check.java that describe
 * the documented behaviour, let a failing check lead you to the bug, then fix it.
 */
class TicketQueue {
    static final int CAPACITY = 5;
    private final List<String> tickets = new ArrayList<>();

    /**
     * Adds a ticket to the back of the queue.
     * Throws IllegalArgumentException for a null or blank ticket and
     * IllegalStateException when the queue already holds CAPACITY tickets.
     */
    void add(String ticket) {
        if (ticket == null || ticket.isBlank()) {
            throw new IllegalArgumentException("Ticket text is required");
        }
        if (tickets.size() >= CAPACITY) {
            throw new IllegalStateException("Queue is full");
        }
        tickets.add(ticket);
    }

    /** Removes and returns the ticket that has waited longest. Throws NoSuchElementException when empty. */
    String next() {
        if (tickets.isEmpty()) {
            throw new NoSuchElementException("No tickets are waiting");
        }
        return tickets.remove(0);
    }

    int size() {
        return tickets.size();
    }

    boolean isEmpty() {
        return tickets.isEmpty();
    }
}
