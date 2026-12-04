package qa.utils;

import io.qameta.allure.Step;
import org.testng.Assert;

public final class AssertionHelper {

    private AssertionHelper() {
    }

    @Step("Assert equals [{context}]: expected '{expected}', actual '{actual}'")
    public static <T> void assertEquals(T actual, T expected, String context) {
        Assert.assertEquals(actual, expected, "Mismatch for [" + context + "]");
    }

    @Step("Assert text contains [{context}]: '{expectedSubstring}'")
    public static void assertContains(String actual, String expectedSubstring, String context) {
        Assert.assertNotNull(actual, "Actual text was null for [" + context + "]");
        Assert.assertTrue(
                actual.contains(expectedSubstring),
                "Expected [" + context + "] to contain '" + expectedSubstring + "' but got '" + actual + "'"
        );
    }

    @Step("Assert condition is true [{context}]: {description}")
    public static void assertTrue(boolean condition, String description, String context) {
        Assert.assertTrue(condition, description + " [" + context + "]");
    }

    @Step("Assert not null [{context}]: {description}")
    public static void assertNotNull(Object object, String description, String context) {
        Assert.assertNotNull(object, description + " [" + context + "]");
    }
}