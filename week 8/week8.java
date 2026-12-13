
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.println("Length: " + email.length());

        String trimmed = email.trim();
        System.out.println("Trimmed: " + trimmed);

        String lower = trimmed.toLowerCase();
        System.out.println("Lowercase: " + lower);

        int pos = lower.indexOf('@');

        if (pos == -1) {
            System.out.println("Invalid email");
            sc.close();
            return;
        }

        String username = lower.substring(0, pos);
        String domain = lower.substring(pos + 1);

        System.out.println("Username: " + username);
        System.out.println("Domain: " + domain);

        System.out.println("Valid domain: " +
                domain.equals("bmsce.ac.in"));

        System.out.println("Starts with 001: " +
                lower.startsWith("001"));

        System.out.println("Ends with bmsce.ac.in: " +
                lower.endsWith("bmsce.ac.in"));

        System.out.println("Updated email: " +
                lower.replace("bmsce.ac.in", "cse.bmsce.ac.in"));

        System.out.println("Contains cse: " +
                lower.contains("cse"));

        System.out.print("Enter another email: ");
        String email2 = sc.nextLine().trim();

        System.out.println("Emails are identical: " +
                lower.equalsIgnoreCase(email2));

        sc.close();
    }
}
