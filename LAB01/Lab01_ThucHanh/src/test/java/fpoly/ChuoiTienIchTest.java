package fpoly;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class ChuoiTienIchTest {
    private final ChuoiTienIch chuoi = new ChuoiTienIch();

    @Test
    void testDaoNguoc() {
        assertEquals("cba", chuoi.daoNguoc("abc"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"aba", "Level", "radar", "x"})
    void testLaDoiXung(String s) {
        assertTrue(chuoi.laDoiXung(s));
    }

    @ParameterizedTest
    @CsvSource({"java, 2", "fpoly, 2", "xyz, 1", "bcd, 0"})
    void testDemNguyenAm(String s, int expected) {
        assertEquals(expected, chuoi.demNguyenAm(s));
    }
}
