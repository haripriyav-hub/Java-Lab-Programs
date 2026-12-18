import java.util.Scanner;

public class Program8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String VALID_DOMAIN = "bmsce.ac.in";

        System.out.print("Enter student email address: ");
        String email = sc.nextLine();

        // 9. Trim spaces
        String trimmed = email.trim();
        System.out.println("Trimmed email: '" + trimmed + "'");

        // 1. Length
        System.out.println("Length: " + trimmed.length());

        int at = trimmed.indexOf('@');
        if (at < 0) {
            System.out.println("Invalid email: '@' not found.");
            return;
        }

        // 2. Username
        String username = trimmed.substring(0, at);
        System.out.println("Username: " + username);

        // 3. Domain and comparison
        String domain = trimmed.substring(at + 1);
        System.out.println("Domain: " + domain);
        if (domain.equals(VALID_DOMAIN))
            System.out.println("Email belongs to the institution.");
        else
            System.out.println("Email does NOT belong to the institution.");

        // 4. Lowercase
        System.out.println("Lowercase: " + trimmed.toLowerCase());

        // 5. Starts with prefix
        System.out.print("Enter prefix to check (e.g. registration number): ");
        String prefix = sc.nextLine();
        if (trimmed.startsWith(prefix))
            System.out.println("Email starts with '" + prefix + "'.");
        else
            System.out.println("Email does not start with '" + prefix + "'.");

        // 6. Ends with valid domain
        if (trimmed.endsWith(VALID_DOMAIN))
            System.out.println("Email ends with the valid domain " + VALID_DOMAIN + ".");
        else
            System.out.println("Email does not end with the valid domain.");

        // 7. Replace domain
        System.out.println("Updated email: " + trimmed.replace(VALID_DOMAIN, "cse.bmsce.ac.in"));

        // 8. Contains
        System.out.print("Enter character/sequence to search (e.g. cse or 2025): ");
        String seq = sc.nextLine();
        if (trimmed.contains(seq))
            System.out.println("Email contains '" + seq + "'.");
        else
            System.out.println("Email does not contain '" + seq + "'.");

        // 10. Compare two emails ignoring case
        System.out.print("Enter first email: ");
        String e1 = sc.nextLine();
        System.out.print("Enter second email: ");
        String e2 = sc.nextLine();
        if (e1.equalsIgnoreCase(e2))
            System.out.println("The two email addresses are identical (ignoring case).");
        else
            System.out.println("The two email addresses are different.");
    }
}
