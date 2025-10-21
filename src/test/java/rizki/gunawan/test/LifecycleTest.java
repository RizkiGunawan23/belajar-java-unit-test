package rizki.gunawan.test;

import org.junit.jupiter.api.Test;

public class LifecycleTest {
    private String temp;

    @Test
    void testA() {
        temp = "Rizki Gunawan";
    }

    @Test
    void testB() {
        System.out.println(temp);
    }
}