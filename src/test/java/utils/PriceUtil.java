package utils;

import java.math.BigDecimal;

public final class PriceUtil {

    private PriceUtil() {
    }

    public static BigDecimal parse(String priceText) {
        return new BigDecimal(priceText.replaceAll("[^0-9.]", ""));
    }
}