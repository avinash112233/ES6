import java.util.List;
import java.util.Scanner;

/**
 * A simple console-based multiple-choice Java quiz.
 *
 * Compile:  javac -d out src/*.java
 * Run:      java -cp out QuizApp
 */
public class QuizApp {

    public static void main(String[] args) {
        List<Question> questions = QuizBank.getJavaBasicsQuiz();
        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println(" Java Basics Quiz - " + questions.size() + " questions");
        System.out.println("========================================");
        System.out.println("Answer each question by typing the number of your choice.\n");

        int score = 0;
        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            System.out.println("Q" + (i + 1) + ". " + question.getPrompt());

            String[] options = question.getOptions();
            for (int j = 0; j < options.length; j++) {
                System.out.println("  " + (j + 1) + ") " + options[j]);
            }

            int chosenIndex = readValidChoice(scanner, options.length);
            if (question.isCorrect(chosenIndex)) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Incorrect. Correct answer: " + question.getCorrectAnswerText());
                System.out.println("Explanation: " + question.getExplanation() + "\n");
            }
        }

        printResults(score, questions.size());
    }

    private static int readValidChoice(Scanner scanner, int optionCount) {
        while (true) {
            System.out.print("Your answer (1-" + optionCount + "): ");
            if (!scanner.hasNextLine()) {
                // No more input available (e.g. piped input ran out); default to an invalid choice.
                return -1;
            }
            String line = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= optionCount) {
                    return choice - 1;
                }
            } catch (NumberFormatException ignored) {
                // fall through to the error message below
            }
            System.out.println("Please enter a number between 1 and " + optionCount + ".");
        }
    }

    private static void printResults(int score, int total) {
        double percentage = total == 0 ? 0 : (score * 100.0) / total;
        System.out.println("========================================");
        System.out.printf("You scored %d/%d (%.1f%%)%n", score, total, percentage);
        System.out.println(gradeMessage(percentage));
        System.out.println("========================================");
    }

    private static String gradeMessage(double percentage) {
        if (percentage == 100) {
            return "Perfect score! You know your Java basics cold.";
        } else if (percentage >= 80) {
            return "Great job! You have a strong grasp of Java basics.";
        } else if (percentage >= 50) {
            return "Not bad! Review the explanations above to sharpen up.";
        } else {
            return "Keep practicing! Revisit the topics you missed.";
        }
    }
}
