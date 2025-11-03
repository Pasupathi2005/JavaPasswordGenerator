package Project1;

import java.security.SecureRandom;
import java.util.Scanner;

public class PasswordGenerator {

	    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
	    private static final String NUMBERS = "0123456789";
	    private static final String SPECIAL = "!@#$%^&*()-_=+<>?/";

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        SecureRandom random = new SecureRandom();
	        StringBuilder characterPool = new StringBuilder();

	        System.out.print("Enter password length: ");
	        int length = sc.nextInt();
	        sc.nextLine(); // consume newline

	        System.out.print("Include uppercase letters? (y/n): ");
	        if (sc.nextLine().equalsIgnoreCase("y")) {
	            characterPool.append(UPPERCASE);
	        }

	        System.out.print("Include lowercase letters? (y/n): ");
	        if (sc.nextLine().equalsIgnoreCase("y")) {
	            characterPool.append(LOWERCASE);
	        }

	        System.out.print("Include numbers? (y/n): ");
	        if (sc.nextLine().equalsIgnoreCase("y")) {
	            characterPool.append(NUMBERS);
	        }

	        System.out.print("Include special characters? (y/n): ");
	        if (sc.nextLine().equalsIgnoreCase("y")) {
	            characterPool.append(SPECIAL);
	        }

	        if (characterPool.isEmpty()) {
	            System.out.println("No character types selected. Please try again!");
	            return;
	        }

	        StringBuilder password = new StringBuilder();
	        for (int i = 0; i < length; i++) {
	            int index = random.nextInt(characterPool.length());
	            password.append(characterPool.charAt(index));
	        }

	        System.out.println("\nGenerated Password: " + password);
	    }
	}



