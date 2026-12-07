package utils;

public final class DataUtil {

    private DataUtil() {
    }

    public static String uniqueEmail() {
        return "ankur" + System.currentTimeMillis() + "@example.com";
    }
}