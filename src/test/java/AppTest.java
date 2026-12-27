import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {
    @Test
    void greetWithName() {
        assertEquals("Hello, Alex!", App.greet("Alex"));
    }

    @Test
    void greetWithBlank() {
        assertEquals("Hello, stranger!", App.greet("   "));
    }

    @Test
    void addPositiveNumbers() {
        assertEquals(5, App.add(2, 3));
    }

    @Test
    void addNegativeNumbers() {
        assertEquals(-1, App.add(2, -3));
    }

    @Test
    void vibeCheckMonday() {
        assertEquals("Oh no.", App.vibeCheck("Monday"));
    }

    @Test
    void vibeCheckFriday() {
        assertEquals("Almost free!", App.vibeCheck("friday"));
    }

    @Test
    void vibeCheckSunday() {
        assertEquals("Nap time.", App.vibeCheck("SUNDAY"));
    }

    @Test
    void vibeCheckOtherDay() {
        assertEquals("Still surviving.", App.vibeCheck("Wednesday"));
    }
}
