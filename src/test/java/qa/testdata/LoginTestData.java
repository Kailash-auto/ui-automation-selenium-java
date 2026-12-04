package qa.testdata;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;

public record LoginTestData(
        String scenario,
        String username,
        String password,
        String expectedTitle,
        String expectedError
) {
    private static volatile List<LoginTestData> cachedRecords;

    private static String blankToNull(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }

    public static List<LoginTestData> loadDefault() {
        List<LoginTestData> local = cachedRecords;
        if (local != null) {
            return local;
        }
        synchronized (LoginTestData.class) {
            if (cachedRecords != null) {
                return cachedRecords;
            }
            Properties props = new Properties();
            try (InputStream in = LoginTestData.class.getClassLoader()
                    .getResourceAsStream("testdata/login.properties")) {
                if (in == null) {
                    throw new IllegalArgumentException("File not found: testdata/login.properties");
                }
                props.load(in);
            } catch (IOException e) {
                throw new RuntimeException("Failed to load testdata/login.properties", e);
            }

            LoginTestData valid = new LoginTestData(
                    props.getProperty("valid.scenario"),
                    props.getProperty("valid.username"),
                    props.getProperty("valid.password"),
                    blankToNull(props.getProperty("valid.expectedTitle")),
                    blankToNull(props.getProperty("valid.expectedError"))
            );

            LoginTestData locked = new LoginTestData(
                    props.getProperty("locked.scenario"),
                    props.getProperty("locked.username"),
                    props.getProperty("locked.password"),
                    blankToNull(props.getProperty("locked.expectedTitle")),
                    blankToNull(props.getProperty("locked.expectedError"))
            );

            cachedRecords = List.of(valid, locked);
            return cachedRecords;
        }
    }

    public static LoginTestData findScenario(String scenarioName) {
        return loadDefault().stream()
                .filter(data -> scenarioName.equals(data.scenario()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Scenario not found in login data: " + scenarioName));
    }
}