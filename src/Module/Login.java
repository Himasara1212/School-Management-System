package Module;

import java.util.*;

public class Login {

    private String username = "admin";
    private String password = "1234";

    public void login() {
        Scanner sc = new Scanner(System.in);
        boolean log = false;

        while (!log) {
            System.out.print("Username: ");
            String user = sc.nextLine();

            System.out.print("Password: ");
            String pass = sc.nextLine();


            if (!user.equals(username) && !pass.equals(password)) {
                System.out.println("Username and Password are incorrect.");
            }
            else if (!user.equals(username)) {
                System.out.println("Username incorrect.");
            }
            else if (!pass.equals(password)) {
                System.out.println("Password incorrect.");
            }
            else {
                System.out.println("Login successful!");
                log = true;
            }
        }
    }

    public static void main(String[] args) {
        Login l = new Login();
        l.login();
    }
}
