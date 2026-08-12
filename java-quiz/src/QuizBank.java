import java.util.List;

/**
 * Holds the set of questions used by the quiz. Add or edit questions here.
 */
public final class QuizBank {

    private QuizBank() {
    }

    public static List<Question> getJavaBasicsQuiz() {
        return List.of(
            new Question(
                "Which keyword is used to create a subclass in Java?",
                new String[] { "implements", "extends", "inherits", "super" },
                1,
                "'extends' is used for class inheritance; 'implements' is used for interfaces."
            ),
            new Question(
                "What is the default value of a boolean instance variable in Java?",
                new String[] { "true", "false", "null", "0" },
                1,
                "Uninitialized boolean fields default to false."
            ),
            new Question(
                "Which of these collection types does NOT allow duplicate elements?",
                new String[] { "ArrayList", "LinkedList", "HashSet", "Vector" },
                2,
                "Set implementations like HashSet enforce uniqueness."
            ),
            new Question(
                "What does the JVM stand for?",
                new String[] {
                    "Java Verified Machine",
                    "Java Virtual Machine",
                    "Java Variable Method",
                    "Java Version Manager"
                },
                1,
                "JVM = Java Virtual Machine, it executes Java bytecode."
            ),
            new Question(
                "Which access modifier makes a member visible only within its own class?",
                new String[] { "public", "protected", "default", "private" },
                3,
                "'private' restricts visibility to the declaring class only."
            ),
            new Question(
                "Which operator is used to compare two objects for reference equality?",
                new String[] { "==", ".equals()", "===", "compareTo()" },
                0,
                "'==' checks reference equality; use .equals() for logical equality."
            ),
            new Question(
                "What is the parent class of all classes in Java?",
                new String[] { "Class", "Main", "Object", "System" },
                2,
                "Every class implicitly extends java.lang.Object."
            ),
            new Question(
                "Which keyword prevents a method from being overridden?",
                new String[] { "static", "final", "abstract", "const" },
                1,
                "A 'final' method cannot be overridden by subclasses."
            ),
            new Question(
                "Which exception is thrown when dividing an integer by zero?",
                new String[] {
                    "NullPointerException",
                    "NumberFormatException",
                    "ArithmeticException",
                    "IllegalStateException"
                },
                2,
                "Integer division by zero throws ArithmeticException."
            ),
            new Question(
                "Which of these is a functional interface used with lambda expressions?",
                new String[] { "Runnable", "ArrayList", "Scanner", "Thread" },
                0,
                "Runnable has a single abstract method, making it a functional interface."
            )
        );
    }
}
