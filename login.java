package projectswe;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class login {

    public static boolean login() {

        Scanner s = new Scanner(System.in);
        System.out.println("Enter the Username:");
        String userNameInput = s.nextLine().trim();
        System.out.println("Enter the password:");
        String passwordInput = s.nextLine().trim();
        boolean found = false;
        try (BufferedReader reader = new BufferedReader(
                new FileReader("C:\\Users\\Dalal.Co\\Desktop\\users.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                if (parts.length >= 2) {

                    String fileUser = parts[0].trim();
                    String filePass = parts[1].trim();

                    if (fileUser.equals(userNameInput)
                            && filePass.equals(passwordInput)) {
                        found = true;
                        break;
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Error reading users file: " + e.getMessage());
        }

        if (found) {
            System.out.println(
                "Welcome " + userNameInput +
                " to the Event Scheduling System"
            );
        } else {
            System.out.println("Invalid username or password");
        }

        return found;
    }
}