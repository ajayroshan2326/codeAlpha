import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ChatBotEngine chatbot = new ChatBotEngine(); // No-argument constructor
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the AI Chatbot! Type 'exit' to quit.");
        while (true) {
            System.out.print("You: ");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("exit")) {
                break;
            }
            String response = chatbot.getResponse(input);
            System.out.println("Bot: " + response);
        }

        scanner.close();
    }
}
