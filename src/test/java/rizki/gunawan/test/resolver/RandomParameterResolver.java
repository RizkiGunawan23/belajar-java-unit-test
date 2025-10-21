package rizki.gunawan.test.resolver;

import java.util.Random;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolutionException;
import org.junit.jupiter.api.extension.ParameterResolver;

// RandomParameterResolver digunakan untuk menyediakan instance Random
// secara otomatis ke dalam metode pengujian yang memerlukan parameter Random.
// Dengan cara ini, kita tidak perlu membuat instance Random secara manual
// di setiap metode pengujian.
public class RandomParameterResolver implements ParameterResolver {
    private Random random = new Random();

    @Override
    public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext)
            throws ParameterResolutionException {
        return parameterContext.getParameter().getType() == Random.class;
    }

    @Override
    public Object resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext)
            throws ParameterResolutionException {
        return this.random;
    }
}