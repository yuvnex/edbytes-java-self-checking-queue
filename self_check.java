import java.util.NoSuchElementException;

class SelfCheck {

    private static int passed = 0;
    private static int failed = 0;

    static void check(String name, boolean condition) {

        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    static void checkThrows(
            String name,
            Class<? extends Throwable> expected,
            Runnable action) {

        try {
            action.run();

            failed++;
            System.out.println("FAIL  " + name
                    + " (no exception was thrown)");

        } catch (Throwable thrown) {

            if (expected.isInstance(thrown)) {
                passed++;
                System.out.println("PASS  " + name);
            } else {
                failed++;
                System.out.println("FAIL  " + name
                        + " (got "
                        + thrown.getClass().getSimpleName()
                        + ")");
            }
        }
    }

    public static void main(String[] args) {

        System.out.println(
            "Self-check for TicketQueue (fictional help-desk tickets)"
        );

        // Check 1: New queue
        TicketQueue empty = new TicketQueue();

        check("a new queue is empty", empty.isEmpty());

        // Check 2: Size after adding one ticket
        TicketQueue one = new TicketQueue();

        one.add("T-101 Printer offline in Sample Office");

        check("size is 1 after one add", one.size() == 1);

        // Check 3: FIFO serving order
        TicketQueue order = new TicketQueue();

        order.add("T-101");
        order.add("T-102");
        order.add("T-103");

        check("next returns the first added ticket",
                "T-101".equals(order.next()));

        // Check 4: Size after next()
        TicketQueue sizeTest = new TicketQueue();

        sizeTest.add("T-101");
        sizeTest.add("T-102");
        sizeTest.add("T-103");

        sizeTest.next();

        check("size is 2 after one next",
                sizeTest.size() == 2);

        // Check 5: Full queue
        TicketQueue full = new TicketQueue();

        for (int i = 1; i <= TicketQueue.CAPACITY; i++) {
            full.add("T-" + i);
        }

        checkThrows("adding a sixth ticket to a full queue",
                IllegalStateException.class,
                () -> full.add("T-6"));

        // Check 6: Blank ticket
        TicketQueue blank = new TicketQueue();

        checkThrows("adding a blank ticket",
                IllegalArgumentException.class,
                () -> blank.add("   "));

        // Check 7: Empty queue
        TicketQueue emptyTest = new TicketQueue();

        checkThrows("next on an empty queue",
                NoSuchElementException.class,
                () -> emptyTest.next());

        // Final summary
        System.out.println(
                passed + " passed, "
                + failed + " failed, "
                + (passed + failed) + " checks in total."
        );

        // Exit with status 1 if any check fails
        if (failed > 0) {
            System.exit(1);
        }
    }
}