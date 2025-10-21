package rizki.gunawan.test;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class MockTest {
    @Test
    public void test() {
        List<String> list = Mockito.mock(List.class);

        Mockito.when(list.get(0)).thenReturn("Rizki");
        Mockito.when(list.get(100)).thenReturn("Gunawan");

        System.out.println(list.get(0));
        System.out.println(list.get(100));

        Mockito.verify(list, Mockito.times(1)).get(0);
        Mockito.verify(list, Mockito.times(1)).get(100);
    }
}