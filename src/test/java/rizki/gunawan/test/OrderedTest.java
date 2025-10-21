package rizki.gunawan.test;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.TestInstance.Lifecycle;

// Mengatur urutan eksekusi test berdasarkan anotasi @Order
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

// Mengatur urutan eksekusi test berdasarkan nama method
// @TestMethodOrder(MethodOrderer.MethodName.class)

// Mengatur urutan eksekusi test secara acak
// @TestMethodOrder(MethodOrderer.Random.class)
@Tag("ordered-test")

// Defaultnya, JUnit membuat instance baru dari kelas test untuk setiap method
// test.
// Dengan anotasi @TestInstance(Lifecycle.PER_CLASS), JUnit hanya membuat satu
// instance.
// @TestInstance(Lifecycle.PER_METHOD)
// BeforeAll dan AfterAll tidak perlu static lagi karena menggunakan
// Lifecycle.PER_CLASS.
@TestInstance(Lifecycle.PER_CLASS)
public class OrderedTest {
    private int counter = 0;

    @BeforeAll
    public void beforeAll() {
    }

    @AfterAll
    public void afterAll() {
    }

    @Test
    @Order(2)
    public void test2() {
        counter++;
        System.out.println("Counter test2: " + counter);
    }

    @Test
    @Order(3)
    public void test3() {
        counter++;
        System.out.println("Counter test3: " + counter);
    }

    @Test
    @Order(1)
    public void test1() {
        counter++;
        System.out.println("Counter test1: " + counter);
    }
}
