/**
 * Represents a single multiple-choice quiz question.
 */
public class Question {

    private final String prompt;
    private final String[] options;
    private final int correctOptionIndex;
    private final String explanation;

    public Question(String prompt, String[] options, int correctOptionIndex, String explanation) {
        if (options == null || options.length < 2) {
            throw new IllegalArgumentException("A question needs at least 2 options");
        }
        if (correctOptionIndex < 0 || correctOptionIndex >= options.length) {
            throw new IllegalArgumentException("correctOptionIndex out of range");
        }
        this.prompt = prompt;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
        this.explanation = explanation;
    }

    public String getPrompt() {
        return prompt;
    }

    public String[] getOptions() {
        return options;
    }

    public boolean isCorrect(int chosenIndex) {
        return chosenIndex == correctOptionIndex;
    }

    public String getCorrectAnswerText() {
        return options[correctOptionIndex];
    }

    public String getExplanation() {
        return explanation;
    }
}
