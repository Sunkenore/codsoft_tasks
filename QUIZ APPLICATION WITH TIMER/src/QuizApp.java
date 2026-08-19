import java.util.Scanner;
import java.util.concurrent.*;

public 1class QuizApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] questions = {
                "Which language is used for Android development?",
                "Which keyword is used to create a class in Java?",
                "Which is not a primitive data type?",
                "What is the size of int in Java?"
        };

        String[][] options = {
                {"Java", "HTML", "SQL", "CSS"},
                {"class", "define", "struct", "create"},
                {"int", "float", "String", "char"},
                {"8 bits", "16 bits", "32 bits", "64 bits"}
        };

        int[] answers = {1, 1, 3, 3};
        int score = 0;

        System.out.println("===== JAVA QUIZ =====");

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\nQ" + (i + 1) + ". " + questions[i]);

            for (int j = 0; j < 4; j++)
                System.out.println((j + 1) + ". " + options[i][j]);

            System.out.print("Answer (10 seconds): ");

            ExecutorService ex = Executors.newSingleThreadExecutor();
            Future<String> input = ex.submit(() -> sc.nextLine());

            try {
                int choice = Integer.parseInt(
                        input.get(10, TimeUnit.SECONDS)
                );

                if (choice == answers[i]) {
                    System.out.println("Correct!");
                    score++;
                } else {
                    System.out.println("Incorrect!");
                }

            } catch (TimeoutException e) {
                System.out.println("\nTime's up!");
                input.cancel(true);
            } catch (Exception e) {
                System.out.println("Invalid answer!");
            }

            ex.shutdown();
        }

        System.out.println("\n===== RESULT =====");
        System.out.println("Correct Answers: " + score);
        System.out.println("Incorrect Answers: "
                + (questions.length - score));
        System.out.println("Score: " + score + "/" + questions.length);

        sc.close();
    }
}