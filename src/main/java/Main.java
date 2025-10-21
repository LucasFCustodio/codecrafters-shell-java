import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // Uncomment this block to pass the first stage

        Scanner scanner = new Scanner(System.in);
        String input;
        String[] commands = {"exit 0", "exit 1", "echo", "type"};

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
            else if (input.startsWith(commands[2])) {
                System.out.println(input.substring(5));
                System.out.print("$ ");
            }
            else if (input.startsWith(commands[3])) {
                boolean found = false;
                for (int i = 0; i < commands.length - 1; i++) {
                    if (input.substring(5).equals(commands[i])) {
                        System.out.println(input.substring(5) + " is a shell builtin");
                        System.out.print("$ ");
                        found = true;
                        break;
                    }
                }
                if (found == false) {
                    System.out.println(input.substring(5) + ": not found");
                    System.out.print("$ ");
                }
            }
            else {
                System.out.println(input + ": command not found");
                System.out.print("$ ");
            }
        }
    }
}
