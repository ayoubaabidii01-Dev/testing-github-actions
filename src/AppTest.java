public class AppTest {
    private static int passed = 0;
    private static int failed = 0;

    private static void assertEquals(String label, Object expected, Object actual) {
        if (expected.equals(actual)) {
            System.out.println("PASS: " + label);
            passed++;
        } else {
            System.out.println("FAIL: " + label + " | expected: <" + expected + "> but got: <" + actual + ">");
            failed++;
        }
    }

    public static void main(String[] args) {
        assertEquals("greet with name", "Hello, Alex!", App.greet("Alex"));
        assertEquals("greet with blank", "Hello, stranger!", App.greet("   "));
        assertEquals("add positive numbers", 5, App.add(2, 3));
        assertEquals("add negative numbers", -1, App.add(2, -3));
        assertEquals("vibeCheck monday", "Oh no.", App.vibeCheck("Monday"));
        assertEquals("vibeCheck friday", "Almost free!", App.vibeCheck("friday"));
        assertEquals("vibeCheck sunday", "Nap time.", App.vibeCheck("SUNDAY"));
        assertEquals("vibeCheck other day", "Still surviving.", App.vibeCheck("Wednesday"));

        System.out.println("\nResults: " + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }
}
