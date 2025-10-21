package rizki.gunawan.test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.*;

public class ConditionTest {
    @Test
    @EnabledOnOs({ OS.WINDOWS })
    public void testEnabledOnWindows() {
    }

    @Test
    @DisabledOnOs({ OS.WINDOWS })
    public void testDisabledOnWindows() {
    }

    @Test
    @EnabledOnJre({ JRE.JAVA_8 })
    public void testEnabledOnJava8() {
    }

    @Test
    @DisabledOnJre({ JRE.JAVA_8 })
    public void testDisabledOnJava8() {
    }

    @Test
    @EnabledForJreRange(min = JRE.JAVA_8, max = JRE.JAVA_11)
    public void testEnabledOnJava8To11() {
    }

    @Test
    @EnabledForJreRange(min = JRE.JAVA_12, max = JRE.JAVA_17)
    public void testDisabledOnJava12To17() {
    }

    @Test
    @EnabledIfSystemProperty(named = "java.vendor", matches = "Oracle Corporation")
    public void testEnabledOnJava8VendorOracle() {
    }

    @Test
    @DisabledIfSystemProperty(named = "java.vendor", matches = "Oracle Corporation")
    public void testDisabledOnJava8VendorOracle() {
    }

    @Test
    @EnabledIfSystemProperties({
            @EnabledIfSystemProperty(named = "java.vendor", matches = "Oracle Corporation"),
            @EnabledIfSystemProperty(named = "user.language", matches = "en")
    })
    public void testEnabledOnJava8VendorOracleAndUserLanguageEn() {
    }

    @Test
    @DisabledIfSystemProperties({
            @DisabledIfSystemProperty(named = "java.vendor", matches = "Oracle Corporation"),
            @DisabledIfSystemProperty(named = "user.language", matches = "en")
    })
    public void testDisabledOnJava8VendorOracleAndUserLanguageEn() {
    }

    @Test
    @EnabledIfEnvironmentVariable(named = "JAVA_HOME", matches = ".*jdk-8.*")
    public void testEnabledOnJavaHomeJdk8() {
    }

    @Test
    @DisabledIfEnvironmentVariable(named = "JAVA_HOME", matches = ".*jdk-8.*")
    public void testDisabledOnJavaHomeJdk8() {
    }

    @Test
    @EnabledIfEnvironmentVariables({
            @EnabledIfEnvironmentVariable(named = "JAVA_HOME", matches = ".*jdk-8.*"),
            @EnabledIfEnvironmentVariable(named = "GRADLE_HOME", matches = ".*gradle-8.*")
    })
    public void testEnabledOnJavaHomeJdk8AndGradleHomeGradle8() {
    }

    @Test
    @DisabledIfEnvironmentVariables({
            @DisabledIfEnvironmentVariable(named = "JAVA_HOME", matches = ".*jdk-8.*"),
            @DisabledIfEnvironmentVariable(named = "GRADLE_HOME", matches = ".*gradle-8.*")
    })
    public void testDisabledOnJavaHomeJdk8AndGradleHomeGradle8() {
    }
}