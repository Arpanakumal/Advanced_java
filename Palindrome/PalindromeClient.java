import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class PalindromeClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            PalindromeService service = (PalindromeService) registry.lookup("PalindromeService");

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number to check: ");
            int num = sc.nextInt();
            sc.close();

            if(service.isPalindrome(num)) {
                System.out.println(num + " is a palindrome.");
            } else {
                System.out.println(num + " is not a palindrome.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
