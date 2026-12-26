import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

/** Runs the quiz and shows the final scorecard. */
public class Quiz {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Question[] questions = {
            new Question("Which keyword is used to inherit a class in Java?",
                    new String[]{"implements", "extends", "inherits", "super"}, 'B'),
            new Question("Which access modifier hides a field from other classes?",
                    new String[]{"public", "protected", "private", "static"}, 'C'),
            new Question("What is the size of an int in Java?",
                    new String[]{"16 bits", "8 bits", "64 bits", "32 bits"}, 'D'),
            new Question("Which method is the entry point of a Java program?",
                    new String[]{"main()", "start()", "run()", "init()"}, 'A'),
            new Question("Which class is commonly used to read console input?",
                    new String[]{"Printer", "Scanner", "Writer", "System"}, 'B')
        };

        // shuffle so the order changes on every run
        Collections.shuffle(Arrays.asList(questions));

        System.out.println("=====================================");
        System.out.println("           JAVA QUIZ");
        System.out.println("=====================================");

        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            Question q = questions[i];
            q.display(i + 1);
            char choice = readChoice(q.getOptionCount());

            if (q.isCorrect(choice)) {
                score++;
                System.out.println("Correct!");
            } else {
                System.out.println("Wrong. Correct answer: " + q.getAnswer());
            }
            System.out.println("Score: " + score + "/" + (i + 1));
        }

        printScorecard(score, questions.length);
    }

    // accepts only a single letter that matches one of the options
    private static char readChoice(int optionCount) {
        char last = (char) ('A' + optionCount - 1);
        while (true) {
            System.out.print("Your answer (A-" + last + "): ");
            if (!sc.hasNextLine()) {
                System.out.println("\nInput closed. Exiting.");
                System.exit(0);
            }
            String input = sc.nextLine().trim().toUpperCase();
            if (input.length() == 1 && input.charAt(0) >= 'A' && input.charAt(0) <= last) {
                return input.charAt(0);
            }
            System.out.println("Invalid input, try again.");
        }
    }

    private static void printScorecard(int score, int total) {
        double percentage = score * 100.0 / total;
        System.out.println("\n========== SCORECARD ==========");
        System.out.println("Total questions : " + total);
        System.out.println("Correct         : " + score);
        System.out.println("Wrong           : " + (total - score));
        System.out.printf("Percentage      : %.1f%%%n", percentage);
        if (percentage >= 80) {
            System.out.println("Result          : Excellent");
        } else if (percentage >= 50) {
            System.out.println("Result          : Good");
        } else {
            System.out.println("Result          : Needs practice");
        }
    }
}
