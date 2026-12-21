package utils;

import java.math.BigDecimal;
import java.util.*;

public class ListUtils {

    public static <T> boolean isSorted(List<T> list, Comparator<T> comparator) {
        if (list == null || list.size() <= 1) {
            return true;
        }

        for (int i = 0; i < list.size() - 1; i++) {
            // A pair that is out of order means the list is not sorted
            // (equal neighbors are allowed)
            if (comparator.compare(list.get(i), list.get(i + 1)) > 0) {
                return false;
            }
        }
        return true;
    }

    public static List<Double> parsePrices(List<String> prices) {
        return prices.stream()
                .map(price -> price.replaceAll("[^0-9.]", ""))   // keeps digits and the dot only
                .map(Double::parseDouble)
                .toList();
    }

    public static Double parsePrice(String price) {
        return Double.parseDouble(price.replaceAll("[^0-9.]", ""));
    }

    public static BigDecimal parseBigDecimal(String text) {
        return new BigDecimal(text.replaceAll("[^0-9.]", ""));
    }

    public static String value(Map<String, String> data, String key) {
        return Objects.toString(data.get(key), "");
    }
}
