package fpoly;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class AppTest {
    private final App app = new App();

    @ParameterizedTest(name = "{0} is even")
    @ValueSource(ints = {2, 4})
    void testEven(int number) {
        assertTrue(app.isEvenNumber(number));
    }
}
