import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // Uncomment this block to pass the first stage

        Scanner scanner = new Scanner(System.in);
        String input;

        System.out.print("$ ");

        for (int i = 0; i < 1; i++) {
            input = scanner.nextLine();
            System.out.println(input + ": command not found");
            i--;
            System.out.println("$");
            System.out.print(" ");
        }

        scanner.close();
    }
}
