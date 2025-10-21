package rizki.gunawan.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

// @ExtendWith(RandomParameterResolver.class)
// @Extensions({
//         @ExtendWith(RandomParameterResolver.class)
// })
public class RandomCalculatorTest extends AbstractCalculatorTest {
    @Test
    public void testRandom(Random random) {
        int a = random.nextInt();
        int b = random.nextInt();

        int result = calculator.add(a, b);
        int expected = a + b;

        assertEquals(expected, result);
    }

    @DisplayName("Test random calculator")
    @RepeatedTest(value = 10, name = "{displayName} ke {currentRepetition} dari {totalRepetitions}")
    public void testRandomRepeat(Random random) {
        int a = random.nextInt();
        int b = random.nextInt();

        int result = calculator.add(a, b);
        int expected = a + b;

        assertEquals(expected, result);
    }

    @DisplayName("Test random calculator")
    @RepeatedTest(value = 10, name = "{displayName}")
    public void testRandomRepeatInfo(TestInfo info, Random random, RepetitionInfo repetitionInfo) {
        System.out.println(info.getDisplayName() + " ke " + repetitionInfo.getCurrentRepetition() + " dari "
                + repetitionInfo.getTotalRepetitions());

        int a = random.nextInt();
        int b = random.nextInt();

        int result = calculator.add(a, b);
        int expected = a + b;

        assertEquals(expected, result);
    }

    @DisplayName("Test Calculator with Parameter")
    // 0 artinya parameter pertama, 1 artinya parameter kedua, dan seterusnya
    @ParameterizedTest(name = "{displayName} with value {0}")
    @ValueSource(ints = { 1, 2, 3, 4, 5 })
    public void testWithParameter(int value) {
        int expected = value + value;
        int result = calculator.add(value, value);
        assertEquals(expected, result);
    }

    public static List<Integer> parameterSource() {
        return new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
    }

    @DisplayName("Test Calculator")
    @ParameterizedTest(name = "{displayName} with value {0}")
    // Nama method harus sesuai dengan yang di panggil di @MethodSource dan harus
    // static.
    @MethodSource("parameterSource")
    public void testWithMethodSource(Integer value) {
        int expected = value + value;
        int result = calculator.add(value, value);
        assertEquals(expected, result);
    }
}
