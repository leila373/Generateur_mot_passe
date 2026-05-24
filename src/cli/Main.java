package cli;

import generator.genateur_mot_passe;
import Validateur.validateur_mot_passe;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("================================");
        System.out.println(" PASSWORD GENERATOR ");
        System.out.println("================================");

        System.out.print("Password length: ");

        System.out.print("Include uppercase? (true/false): ");

        System.out.print("Include lowercase? (true/false): ");

        System.out.print("Include digits? (true/false): ");

        System.out.print("Include symbols? (true/false): ");

        // Génération du mot de passe
        genateur_mot_passe generator = new genateur_mot_passe();
        String password = generator.toString();

        System.out.println("\nGenerated Password:");
        System.out.println(password);

        // Validation
        validateur_mot_passe validateur = new validateur_mot_passe();
        String result = validateur.validate(password);

        System.out.println("\nStrength:");
        System.out.println(result);

        scanner.close();
    }
}