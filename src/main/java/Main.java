import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // Uncomment this block to pass the first stage
        System.out.print("$ ");

        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        for (int i = 0; i < 1; i++) {
            System.out.println("$ ");
            input = scanner.nextLine();
            System.out.println(input + ": command not found");
            i--;
        }
    }
}
