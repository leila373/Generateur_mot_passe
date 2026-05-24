package generator;

import java.security.SecureRandom;

public class genateur_mot_passe {

    private static final String UPPER =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    private static final String LOWER =
            "abcdefghijklmnopqrstuvwxyz";

    private static final String DIGITS =
            "0123456789";

    private static final String SYMBOLS =
            "!@#$%^&*()-_=+<>?";

    private final SecureRandom random =
            new SecureRandom();

    public genateur_mot_passe() {
    }

    public String generatePassword(
            int length,
            boolean upper,
            boolean lower,
            boolean digits,
            boolean symbols
    ) {

        StringBuilder chars = new StringBuilder();

        if (upper) chars.append(UPPER);
        if (lower) chars.append(LOWER);
        if (digits) chars.append(DIGITS);
        if (symbols) chars.append(SYMBOLS);

        if (chars.isEmpty()) {
            throw new IllegalArgumentException(
                    "No character type selected."
            );
        }

        StringBuilder password =
                new StringBuilder();

        for (int i = 0; i < length; i++) {

            int index = random.nextInt(chars.length());

            password.append(chars.charAt(index));
        }

        return password.toString();
    }
}