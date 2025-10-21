package rizki.gunawan.test;

import org.junit.jupiter.api.Test;
import org.opentest4j.TestAbortedException;

import rizki.gunawan.test.generator.SimpleDisplayNameGenerator;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
// import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.DisplayNameGeneration;

@DisplayNameGeneration(SimpleDisplayNameGenerator.class)
// @DisplayName("Test untuk class Calculator")
public class CalculatorTest {
    private Calculator calculator = new Calculator();

    @BeforeAll
    public static void beforeAll() {
        System.out.println("Before all unit test");
    }

    @AfterAll
    public static void afterAll() {
        System.out.println("After all unit test");
    }

    @BeforeEach
    public void setUp() {
        System.out.println("Before each unit test");
    }

    @AfterEach
    public void tearDown() {
        System.out.println("After each unit test");
    }

    @Test
    // @DisplayName("Test skenario sukses untuk method add(Integer, Integer)")
    public void testAddSuccess() {
        Integer result = calculator.add(10, 30);
        assertEquals(40, result);
        // assertEquals(45, result);
    }

    @Test
    public void testDivideSuccess() {
        Integer result = calculator.divide(100, 10);
        assertEquals(10, result);
    }

    @Test
    public void testDivideFailed() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(7, 0);
        });
    }

    @Test
    @Disabled("Belum diimplementasikan")
    public void testComingSoon() {
    }

    @Test
    public void testAborted() {
        String profile = System.getenv("PROFILE");

        // skip atau batalkan test jika di environment DEV
        if ("PROD".equals(profile))
            throw new TestAbortedException("Test dibatalkan karena di environment PROD");

        System.out.println("Test berjalan karena di environment DEV");
    }

    @Test
    public void testAssumption() {
        // akan throw TestAbortedException jika nilai false
        // skip atau batalkan test jika di environment PROD
        assumeTrue(!"PROD".equals(System.getenv("PROFILE")));
    }
}
