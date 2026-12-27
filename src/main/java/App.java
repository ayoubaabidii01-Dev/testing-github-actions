public class App {
    public static String greet(String name) {
        if (name == null || name.isBlank()) {
            return "Hello, stranger!";
        }
        return "Hello, " + name.trim() + "!";
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static String vibeCheck(String day) {
        if (day == null) {
            return "What even is time?";
        }
        return switch (day.trim().toLowerCase()) {
            case "monday" -> "Oh no.";
            case "friday" -> "Almost free!";
            case "saturday", "sunday" -> "Nap time.";
            default -> "Still surviving.";
        };
    }

    public static void main(String[] args) {
        String name = args.length > 0 ? args[0] : "human";
        String day = args.length > 1 ? args[1] : "monday";

        System.out.println(greet(name));
        System.out.println("Quick math: 2 + 2 = " + add(2, 2));
        System.out.println("Vibe check (" + day + "): " + vibeCheck(day));
    }
}
