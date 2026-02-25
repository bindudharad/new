import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        String correctUser = "admin";
        String correctPass = "password123";

        Scanner sc = new Scanner(System.in);
        System.out.print("Username: ");
        String user = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();
        sc.close();

        if (user.equals(correctUser) && pass.equals(correctPass)) {
            System.out.println("Login successful. Welcome " + user + "!");
        } else if (!user.equals(correctUser) && pass.equals(correctPass)) {
            System.out.println("Incorrect username.");
        } else if (user.equals(correctUser) && !pass.equals(correctPass)) {
            System.out.println("Incorrect password.");
        } else {
            System.out.println("Both username and password are incorrect.");
        }
    }
}
