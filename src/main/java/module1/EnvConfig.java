package module1;

import java.util.HashMap;
import java.util.Map;

public class EnvConfig {
    public static void main(String[] args){

        //Task: Your automation framework reads configuration from two sources: default settings and environment-specific overrides.
        // Create a merged config object. If a setting exists in both, use the environment-specific value.
        //
        //Input:
        Map<String, Object> defaultConfig = new HashMap<>();
        defaultConfig.put("baseUrl", "http://localhost:3000");
        defaultConfig.put("timeout", 30000);
        defaultConfig.put("headless", false);
        defaultConfig.put("browser", "chrome");

        Map<String, Object> ciConfig = new HashMap<>();
        ciConfig.put("baseUrl", "https://staging.example.com");
        ciConfig.put("timeout", 15000);
        ciConfig.put("headless", true);

        //Requirements:
        //- Merge the two maps so that ciConfig values override defaultConfig values.
        //- Settings only in defaultConfig (browser) must be preserved.
        //- Use Map.putAll() to perform the merge.
        Map<String, Object> merged = new HashMap<>(defaultConfig);
        merged.putAll(ciConfig);
        //Target Output:
        //{headless=true, baseUrl=https://staging.example.com, browser=chrome, timeout=15000}
        System.out.println(merged);
        //Extension: Extract the timeout value from the merged map. Explain why you cannot cast it directly
        // to a primitive int without casting it to the Wrapper class Integer first (e.g., (Integer) merged.get("timeout")).
        int timeoutValue = (Integer) merged.get("timeout");
        System.out.println(timeoutValue);
        //Inside the map Java converts all primitive types into their respective objects (int -> Integer), so get() returns an Object.
        //int is a primitive and Object is a reference, they are different types. Casting to Integer first tells Java what the Object
        //really is, then Java unwraps it automatically into an int. If the value was not an Integer
        //the cast would throw ClassCastException at runtime

    }
}
