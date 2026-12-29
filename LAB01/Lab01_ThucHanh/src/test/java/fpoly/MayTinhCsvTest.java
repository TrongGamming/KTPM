package fpoly;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class MayTinhCsvTest {
    private final MayTinh mt = new MayTinh();

    @ParameterizedTest(name = "{0} + {1} = {2}")
    @CsvSource({"1,2,3", "0,0,0", "-5,5,0", "-3,-4,-7", "1000,2000,3000"})
    void testCong(int a, int b, int mongDoi) {
        assertEquals(mongDoi, mt.cong(a, b));
    }
}
