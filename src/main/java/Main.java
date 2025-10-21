import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // Uncomment this block to pass the first stage

        Scanner scanner = new Scanner(System.in);
        String input;
        String[] commands = {"exit 0", "exit 1"};

        System.out.print("$ ");

        while (true) {
            input = scanner.nextLine();
            if (input.equals(commands[0])) {
                System.exit(0);
                scanner.close();
            } else if (input.equals(commands[1])) {
                System.exit(1);
                scanner.close();
            }
            else if (input.startsWith("echo ")) {
                System.out.println(input.substring(5));
                System.out.print("$ ");
            }
            else {
                System.out.println(input + ": command not found");
                System.out.print("$ ");
            }
        }
    }
}
