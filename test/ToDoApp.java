
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class User {
    String username;
    String password;
    List<String> tasks;


    User(String username, String password) {
        this.username = username;
        this.password = password;
        this.tasks = new ArrayList<>();
    }
}

public class ToDoApp {
    static Map<String, User> users = new HashMap<>();
    static User loggedInUser = null;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("ToDo Application");
        loginMenu();
    }
    private static void loginMenu() {
        while (true) {
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    if (loggedInUser != null) {
                        mainMenu();
                    }
                    break;
                case 3:
                    System.out.println("Exiting.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }



    private static void register() {
        System.out.println("create  a username: ");
        String username = scanner.nextLine();

        if (users.containsKey(username)) {
            System.out.println("username already chosen by another users");
        }

        System.out.println("Create a password:");
        String password = scanner.nextLine();

        users.put(username, new User(username , password));
        System.out.println("Account created Successfully. proceed to login phase if u wish ");



    }

    private static void login() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (users.containsKey(username) && users.get(username).password.equals(password)) {
            loggedInUser = users.get(username);
            System.out.println("Logged in as " + username );
            System.out.println("Hello" + "  " + username);
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    private static void mainMenu() {
        while (true) {
            System.out.println("\n1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Logout");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    deleteTask();
                    break;
                    
                case 4:
                    logout();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void addTask() {
        System.out.print("Enter task: ");
        String task = scanner.nextLine();
        loggedInUser.tasks.add(task);
        System.out.println("Task added.");
    }

    private static void viewTasks() {
        System.out.println("Tasks:");
        for (int i = 0; i < loggedInUser.tasks.size(); i++) {
            System.out.println((i + 1) + " " + loggedInUser.tasks.get(i));
        }
    }

    private static void deleteTask() {
        viewTasks();
        System.out.print("Enter task number to delete: ");
        int index = scanner.nextInt() - 1;
        scanner.nextLine(); // consume newline
        if (index >= 0 && index < loggedInUser.tasks.size()) {
            loggedInUser.tasks.remove(index);
            System.out.println("Task deleted.");
        } else {
            System.out.println("Invalid task number.");
        }
    }


    private static void logout() {
        loggedInUser = null;
        System.out.println("Logged out.");
    }
}