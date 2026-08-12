# Java Basics Quiz

A small console-based, multiple-choice quiz written in plain Java (no build
tool or external dependencies required).

## Structure

- `src/Question.java` – model for a single multiple-choice question.
- `src/QuizBank.java` – the list of questions/answers. Edit this file to add,
  remove, or change quiz questions.
- `src/QuizApp.java` – the runnable quiz: prompts each question, validates
  input, tracks the score, and prints a final result with feedback.

## Compile

```bash
cd java-quiz
javac -d out src/*.java
```

## Run

```bash
java -cp out QuizApp
```

You'll be shown one question at a time with numbered options; type the
number of your answer and press Enter. After all questions, you'll see your
score, percentage, and a short feedback message.

## Customizing the quiz

Add a new `Question` to the list returned by
`QuizBank.getJavaBasicsQuiz()`:

```java
new Question(
    "Your question text?",
    new String[] { "Option A", "Option B", "Option C", "Option D" },
    1, // zero-based index of the correct option (Option B here)
    "A short explanation shown when the answer is wrong."
)
```
