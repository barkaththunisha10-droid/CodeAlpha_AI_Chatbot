
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       WELCOME TO AI CHATBOT");
        System.out.println("================================");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("Hello " + name + "!");
        System.out.println("How can I help you?");

        while (true) {

            System.out.print("\nYou: ");
            String input = sc.nextLine().toLowerCase();

            if (input.contains("hello") ||
                input.contains("hi")) {

                System.out.println("Bot: Hello! Nice to meet you.");

            } else if (input.contains("name")) {

                System.out.println("Bot: My name is AI Chatbot.");

            } else if (input.contains("how are you")) {

                System.out.println("Bot: I am fine! How are you?");

            } else if (input.contains("time")) {

                System.out.println("Bot: Current time is "
                        + LocalTime.now());

            } else if (input.contains("date")) {

                System.out.println("Bot: Today's date is "
                        + LocalDate.now());

            } else if (input.contains("college")) {

                System.out.println("Bot: College is a place to learn and grow.");

            } else if (input.contains("java")) {

                System.out.println("Bot: Java is a popular programming language.");

            } else if (input.contains("bye") ||
                       input.contains("exit")) {

                System.out.println("Bot: Goodbye! Have a nice day.");
                break;

            } else {

                System.out.println("Bot: Sorry, I don't understand.");
            }
        }

        sc.close();
    }
}
