package Validateur;

public class validateur_mot_passe {

    public String validate(String password) {

        int score = 0;

        if (password.length() >= 8)
            score += 20;

        if (password.matches(".*[A-Z].*"))
            score += 20;

        if (password.matches(".*[a-z].*"))
            score += 20;

        if (password.matches(".*\\d.*"))
            score += 20;

        if (password.matches(".*[!@#$%^&*()\\-_=+<>?].*"))
            score += 20;

        if (score <= 20)
            return "VERY WEAK";

        if (score <= 40)
            return "WEAK";

        if (score <= 60)
            return "MEDIUM";

        if (score <= 80)
            return "STRONG";

        return "VERY STRONG";
    }
}