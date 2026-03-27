package util;

public class Validate {

    public static boolean isEmail(String email) {
        return email != null && email.contains("@");
    }
}