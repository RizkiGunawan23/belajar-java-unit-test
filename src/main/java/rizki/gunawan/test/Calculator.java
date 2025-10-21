package rizki.gunawan.test;

public class Calculator {
    public static void main(String[] args) {
        System.getProperties().forEach((key, value) -> {
            System.out.println("key: " + key + ", value: " + value);
        });
    }

    public Integer add(Integer first, Integer second) {
        return first + second;
    }

    public Integer divide(Integer numerator, Integer denominator) {
        if (denominator == 0)
            throw new IllegalArgumentException("Denominator cannot be zero");

        return numerator / denominator;
    }
}