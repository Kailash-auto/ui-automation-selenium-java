package qa.datasetup;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.stream.Collectors;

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

    private static LoginTestData fromPrefix(Properties props, String prefix) {
        return new LoginTestData(
                props.getProperty(prefix + ".scenario"),
                props.getProperty(prefix + ".username"),
                props.getProperty(prefix + ".password"),
                blankToNull(props.getProperty(prefix + ".expectedTitle")),
                blankToNull(props.getProperty(prefix + ".expectedError"))
        );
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

            Set<String> prefixes = props.stringPropertyNames().stream()
                    .filter(key -> key.endsWith(".scenario"))
                    .map(key -> key.substring(0, key.indexOf(".scenario")))
                    .collect(Collectors.toSet());

            List<String> orderedPrefixes = new ArrayList<>();
            for (String preferred : List.of("valid", "locked", "invalid")) {
                if (prefixes.remove(preferred)) {
                    orderedPrefixes.add(preferred);
                }
            }
            prefixes.stream().sorted(Comparator.naturalOrder()).forEach(orderedPrefixes::add);

            List<LoginTestData> loaded = orderedPrefixes.stream()
                    .map(prefix -> fromPrefix(props, prefix))
                    .toList();

            cachedRecords = List.copyOf(loaded);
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