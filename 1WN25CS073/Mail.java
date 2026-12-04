import java.util.Scanner;

public class Mail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        // 1. Find length
        System.out.println("1.Length: " + email.length());

        // 2. Extract username
        int pos = email.indexOf('@');
        String username = email.substring(0, pos);
        System.out.println("2.Username: " + username);

        // 3. Extract and compare domain
        String domain = email.substring(pos + 1);
        System.out.println("3.Domain: " + domain);

        // 4. Convert to lowercase
        String lower = email.toLowerCase();
        System.out.println("4.Lowercase: " + lower);

        // 5. Check starting prefix
        System.out.print("Enter prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix))
            System.out.println("5.Email starts with given prefix");
        else
            System.out.println("5.Email does not start with given prefix");

        // 6. Check ending domain
        if (lower.endsWith("bmsce.ac.in"))
            System.out.println("6.Valid domain");
        else
            System.out.println("6.Invalid domain");

        // 7. Replace domain
        String updated = lower.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("7.Updated email: " + updated);

        // 8. Check character or sequence
        System.out.print("Enter sequence to search: ");
        String str = sc.nextLine();

        if (lower.contains(str))
            System.out.println("8.Sequence found");
        else
            System.out.println("8.Sequence not found");

        // 9. Remove leading and trailing spaces
        String trimmed = email.trim();
        System.out.println("9.Trimmed email: " + trimmed);

        // 10. Compare two email addresses
        System.out.print("Enter another email: ");
        String email2 = sc.nextLine();

        if (email.equalsIgnoreCase(email2))
            System.out.println("10.Both emails are identical");
        else
            System.out.println("10.Emails are not identical");

        sc.close();
    }
}
                                 