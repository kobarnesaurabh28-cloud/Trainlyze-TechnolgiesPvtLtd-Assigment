/** One multiple choice question with its options and correct answer. */
public class Question {

    private final String prompt;
    private final String[] options;
    private final char answer;

    public Question(String prompt, String[] options, char answer) {
        this.prompt = prompt;
        this.options = options;
        this.answer = answer;
    }

    public void display(int number) {
        System.out.println("\nQ" + number + ". " + prompt);
        char label = 'A';
        for (String option : options) {
            System.out.println("   " + label + ") " + option);
            label++;
        }
    }

    public boolean isCorrect(char choice) {
        return choice == answer;
    }

    public char getAnswer() {
        return answer;
    }

    public int getOptionCount() {
        return options.length;
    }
}
