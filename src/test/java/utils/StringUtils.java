package utils;

import lombok.experimental.UtilityClass;

@UtilityClass
public class StringUtils {
    private final String DOUBLE_REGEX = "[^\\d.]";
    private final String FREE = "free";

    public Double getDoubleFromString(String text) {
        return Double.parseDouble(text.replaceAll(DOUBLE_REGEX, ""));
    }

    public Double getPriceFromString(String price) {
        if (price.toLowerCase().startsWith(FREE)) {
            return 0.0;
        }
        return getDoubleFromString(price);
    }
}
