package fpoly;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TestJUnit {
    @Test
    public void testSetup() {
        String str = "Junit is working fine";
        assertEquals("Junit is working fine", str);
    }
}
