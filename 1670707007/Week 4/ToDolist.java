import java.util.ArrayList;
import java.util.Scanner;

public class ToDolist {
    private ArrayList<String> tasks;
    private Scanner scanner;
    
    // ANSI Color Codes for beautiful output
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String PURPLE = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String WHITE = "\u001B[37m";
    private static final String BOLD = "\u001B[1m";
    
    public ToDolist() {
        tasks = new ArrayList<>();
        scanner = new Scanner(System.in);
    }
    
    public void run() {
        displayWelcomeScreen();
        displayMenu();
        
        while (true) {
            System.out.print(CYAN + "\n" + "═".repeat(50) + RESET);
            System.out.print(YELLOW + "\n" + BOLD + "Enter command" + RESET + CYAN + " ➤ " + RESET);
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                continue;
            }
            
            String[] parts = input.split(" ", 2);
            String command = parts[0].toLowerCase();
            
            switch (command) {
                case "add":
                    if (parts.length > 1) {
                        addTask(parts[1]);
                    } else {
                        displayError("Please specify the task to add");
                    }
                    break;
                    
                case "list":
                    listTasks();
                    break;
                    
                case "remove":
                    if (parts.length > 1) {
                        try {
                            int index = Integer.parseInt(parts[1]);
                            removeTask(index);
                        } catch (NumberFormatException e) {
                            displayError("Please enter a valid number");
                        }
                    } else {
                        displayError("Please specify the task number to remove");
                    }
                    break;
                    
                case "help":
                    displayMenu();
                    break;
                    
                case "exit":
                case "quit":
                    displayGoodbye();
                    return;
                    
                default:
                    displayError("Invalid command. Type 'help' to see available commands");
                    break;
            }
        }
    }
    
    private void displayWelcomeScreen() {
        System.out.println(CYAN + "╔" + "═".repeat(48) + "╗" + RESET);
        System.out.println(CYAN + "║" + RESET + " " + BOLD + PURPLE + "🎯 WELCOME TO YOUR TO-DO LIST MANAGER 🎯" + RESET + " " + CYAN + "║" + RESET);
        System.out.println(CYAN + "╚" + "═".repeat(48) + "╝" + RESET);
        System.out.println();
        System.out.println(YELLOW + "✨ Stay organized and get things done! ✨" + RESET);
        System.out.println();
    }
    
    private void displayMenu() {
        System.out.println(BOLD + BLUE + "📋 Available Commands:" + RESET);
        System.out.println();
        System.out.println(GREEN + "  ➤ " + RESET + BOLD + "add <task>" + RESET + "     " + WHITE + "Add a new task to your list" + RESET);
        System.out.println(GREEN + "  ➤ " + RESET + BOLD + "list" + RESET + "         " + WHITE + "Display all your tasks" + RESET);
        System.out.println(GREEN + "  ➤ " + RESET + BOLD + "remove <number>" + RESET + WHITE + " Remove a task by its number" + RESET);
        System.out.println(GREEN + "  ➤ " + RESET + BOLD + "help" + RESET + "         " + WHITE + "Show this help menu" + RESET);
        System.out.println(GREEN + "  ➤ " + RESET + BOLD + "exit/quit" + RESET + "    " + WHITE + "Exit the program" + RESET);
        System.out.println();
    }
    
    private void displayError(String message) {
        System.out.println(RED + "❌ Error: " + message + RESET);
    }
    
    private void displaySuccess(String message) {
        System.out.println(GREEN + "✅ " + message + RESET);
    }
    
    private void displayGoodbye() {
        System.out.println();
        System.out.println(CYAN + "╔" + "═".repeat(48) + "╗" + RESET);
        System.out.println(CYAN + "║" + RESET + " " + BOLD + YELLOW + "👋 Thank you for using To-Do List Manager! 👋" + RESET + " " + CYAN + "║" + RESET);
        System.out.println(CYAN + "╚" + "═".repeat(48) + "╝" + RESET);
        System.out.println();
        System.out.println(PURPLE + "🌟 Keep being productive! 🌟" + RESET);
    }
    
    private void addTask(String task) {
        tasks.add(task);
        displaySuccess("Task '" + task + "' has been added successfully!");
    }
    
    private void listTasks() {
        System.out.println();
        if (tasks.isEmpty()) {
            System.out.println(YELLOW + "📝 Your task list is empty!" + RESET);
            System.out.println(WHITE + "   Add some tasks to get started! 🚀" + RESET);
        } else {
            System.out.println(BOLD + BLUE + "📋 Your Task List:" + RESET);
            System.out.println(CYAN + "┌" + "─".repeat(48) + "┐" + RESET);
            for (int i = 0; i < tasks.size(); i++) {
                String taskNumber = String.format("%2d", i + 1);
                System.out.println(CYAN + "│" + RESET + " " + GREEN + taskNumber + RESET + ". " + WHITE + tasks.get(i) + " ".repeat(Math.max(0, 40 - tasks.get(i).length())) + CYAN + "│" + RESET);
            }
            System.out.println(CYAN + "└" + "─".repeat(48) + "┘" + RESET);
            System.out.println(BOLD + PURPLE + "Total tasks: " + tasks.size() + RESET);
        }
    }
    
    private void removeTask(int index) {
        if (index < 1 || index > tasks.size()) {
            displayError("Invalid task number! Please enter a number between 1-" + tasks.size());
            return;
        }
        
        String removedTask = tasks.remove(index - 1);
        displaySuccess("Task '" + removedTask + "' has been removed successfully!");
    }
    
    public static void main(String[] args) {
        ToDolist todoList = new ToDolist();
        todoList.run();
    }
}
