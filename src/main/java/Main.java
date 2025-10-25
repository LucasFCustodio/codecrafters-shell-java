import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // Uncomment this block to pass the first stage

        String input;
        Scanner scanner = new Scanner(System.in);
        String[] commands = {"exit", "echo", "type", "pwd", "cd"};
        String[] splitInput;
        String pathCommands = System.getenv("PATH");
        String[] pathCommand = pathCommands.split(":");

        System.out.print("$ ");

        while (true) {
            input = scanner.nextLine();
            splitInput = input.split(" ");
            //code for the exit 0 command
            if (input.equals(commands[0] + " 0")) {
                System.exit(0);
                scanner.close();
            }
            //code for the exit 1 command
            else if (input.equals(commands[0] + " 1")) {
                System.exit(1);
                scanner.close();
            }
            //code for the echo command
            else if (input.startsWith(commands[1])) {
                System.out.println(input.substring(5));
                System.out.print("$ ");
            }
            //Code for the type command
            else if (input.startsWith(commands[2])) {
                boolean found = false;
                //Check if the command is a shell builtin
                for (int i = 0; i < commands.length; i++) {
                    if (input.substring(5).startsWith(commands[i])) {
                        System.out.println(input.substring(5) + " is a shell builtin");
                        System.out.print("$ ");
                        found = true;
                        break;
                    }
                }
                //If it is not a builtin command, go through every directory in PATH, and check if
                //that directory contains the file, and has execute permissions
                if (found == false) {
                    //For every i, go into the path_command[i], and check if th file exists
                    //in that directory
                    for (int i = 0; i <pathCommand.length; i++) {
                        //The first argument of File is the directory (specifiedd by the i),
                        //the second is the file name
                        File file = new File(pathCommand[i], splitInput[1]);
                        if (file.exists() && file.canExecute()) {
                            System.out.println(splitInput[1] + " is " + file.getAbsolutePath());
                            System.out.print("$ ");
                            found = true;
                            break;
                        }
                    }
                }
                if (found == false) {
                    System.out.println(splitInput[1] + ": not found");
                    System.out.print("$ ");
                }
            }
            //Code for the pwd command
            else if (input.equals(commands[3])) {
                System.out.println(System.getProperty("user.dir"));
                System.out.print("$ ");
            }
            //Code for the cd command
            else if (input.startsWith("cd")) {
                cd(splitInput[1]);
                System.out.print("$ ");
            }
            //Code for executing outside programs
            else {
                boolean found = false;
                for (int i = 0; i < pathCommand.length; i++) {
                    File file = new File(pathCommand[i], splitInput[0]);
                    //If the program is found at that specific directory, and has execute permissions
                    //then create a process instance, execute it, and print it to System.out
                    if (file.exists() && file.canExecute()) {                                                
                        Process process = Runtime.getRuntime().exec(input.split(" "));
                        process.getInputStream().transferTo(System.out);
                        System.out.print("$ ");
                        found = true;
                        break;
                    }
                }
                if (found == false) {
                    System.out.println(input + ": command not found");
                    System.out.print("$ ");
                }
                //Below is the code for command not
                //System.out.println(input + ": command not found");
                //System.out.print("$ ");
            }
        }
    }

    //cd function
    private static void cd(String newDirectory) {
        File dir = new File(newDirectory);
        if (dir.exists() && dir.isDirectory()) {
            System.setProperty("user.dir", dir.getAbsolutePath());
        } else {
            System.out.println("cd: no such file or directory: " + newDirectory);
        }
    }
}
