
import java.util.Scanner;

public class QuizGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score = 0;

        String[] questions = {
            "Which language is used for Android development?",
            "Which keyword creates an object in Java?",
            "Which method is the starting point of Java?",
            "Which loop executes at least once?",
            "Which symbol ends a Java statement?"
        };

        String[][] options = {
            {"a) HTML", "b) Java", "c) CSS"},
            {"a) class", "b) static", "c) new"},
            {"a) main()", "b) start()", "c) run()"},
            {"a) for", "b) while", "c) do-while"},
            {"a) .", "b) ;", "c) :"}
        };

        String[] answers = {"b", "c", "a", "c", "b"};

        System.out.println("================================");
        System.out.println("          JAVA QUIZ GAME");
        System.out.println("================================");

        System.out.println("Welcome to the Quiz Game!");
        System.out.println("Answer all 5 questions.\n");

        for (int i = 0; i < questions.length; i++) {

            System.out.println((i + 1) + ". " + questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (a/b/c): ");

            String userAnswer = sc.nextLine().trim();

            if (userAnswer.equalsIgnoreCase(answers[i])) {

                System.out.println("Correct Answer!");
                score++;

            } else {

                System.out.println("Wrong Answer!");
                System.out.println(
                    "Correct answer: " + answers[i]
                );
            }

            System.out.println();
        }

        System.out.println("================================");
        System.out.println("             QUIZ RESULT");
        System.out.println("================================");

        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " + (questions.length - score));
        System.out.println("Your Score: " + score + "/" + questions.length);

        if (score == 5) {

            System.out.println("Excellent Performance!");

        } else if (score >= 3) {

            System.out.println("Good Job! Keep Learning!");

        } else {

            System.out.println("Keep Practicing! You Can Improve!");

        }

        System.out.println("Thank you for playing!");

        sc.close();
    }
}
