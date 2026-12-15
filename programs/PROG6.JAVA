import java.util.Scanner;

public class EmailOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student's email address: ");
        String rawEmail = sc.nextLine();

        String email = rawEmail.trim();
        System.out.println("9. Trimmed email: \"" + email + "\"");

        System.out.println("1. Length of email: " + email.length());

        int atIndex = email.indexOf('@');
        if (atIndex != -1) {
            String username = email.substring(0, atIndex);
            System.out.println("2. Username: " + username);

            String domain = email.substring(atIndex + 1);
            System.out.println("3. Domain: " + domain);
            if (domain.equals("bmsce.ac.in")) {
                System.out.println("   Verified: Email belongs to BMSCE.");
            } else {
                System.out.println("   Not Verified: Email does not belong to BMSCE.");
            }
        } else {
            System.out.println("2 & 3. Invalid email format (missing @).");
        }

        String lowerEmail = email.toLowerCase();
        System.out.println("4. Lowercase email: " + lowerEmail);

        System.out.print("\nEnter prefix to check: ");
        String prefix = sc.nextLine();
        if (email.startsWith(prefix)) {
            System.out.println("5. Email starts with prefix \"" + prefix + "\".");
        } else {
            System.out.println("5. Email does NOT start with prefix \"" + prefix + "\".");
        }

        System.out.println("6. Ends with \"bmsce.ac.in\": " + email.endsWith("bmsce.ac.in"));

        String updatedEmail = email.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("7. Updated email: " + updatedEmail);

        System.out.print("\nEnter character or sequence to search: ");
        String seq = sc.nextLine();
        System.out.println("8. Contains \"" + seq + "\": " + email.contains(seq));

        System.out.print("\nEnter second email address to compare: ");
        String secondEmail = sc.nextLine().trim();
        if (email.equalsIgnoreCase(secondEmail)) {
            System.out.println("10. Both email addresses are identical (ignoring case).");
        } else {
            System.out.println("10. The two email addresses are different.");
        }

        sc.close();
    }
}

