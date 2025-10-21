package rizki.gunawan.test;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;

@DisplayName("Test with TestInfo interface")
public class InformationTest {
    @Test
    // @Tag("cool")
    @Tags({
            @Tag("information-test"),
            @Tag("test-info")
    })
    @DisplayName("This is test one")
    public void testOne(TestInfo testInfo) {
        System.out.println("Display name: " + testInfo.getDisplayName());
        System.out.println("Tags: " + testInfo.getTags());
        System.out.println("Test class: " + testInfo.getTestClass().orElse(null));
        System.out.println("Test method: " + testInfo.getTestMethod().orElse(null));
    }
}