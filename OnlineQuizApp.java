import java.util.*;

class Question {
    String question;
    List<String> options;
    char correctAnswer;

    Question(String question, List<String> options, char correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

public class OnlineQuizApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // List of Questions
        List<Question> quiz = new ArrayList<>();
        quiz.add(new Question(
                "1. What is the capital of India?",
                Arrays.asList("A. New Delhi", "B. Mumbai", "C. Kolkata", "D. Chennai"),
                'A'
        ));
        quiz.add(new Question(
                "2. Which planet is known as the Red Planet?",
                Arrays.asList("A. Earth", "B. Mars", "C. Jupiter", "D. Venus"),
                'B'
        ));
        quiz.add(new Question(
                "3. Who is the founder of Java?",
                Arrays.asList("A. James Gosling", "B. Dennis Ritchie", "C. Bjarne Stroustrup", "D. Guido van Rossum"),
                'A'
        ));
        quiz.add(new Question(
                "4. Which is the largest ocean in the world?",
                Arrays.asList("A. Atlantic", "B. Indian", "C. Pacific", "D. Arctic"),
                'C'
        ));
        quiz.add(new Question(
                "5. Which data type is used to store true/false values in Java?",
                Arrays.asList("A. int", "B. boolean", "C. String", "D. char"),
                'B'
        ));

        int score = 0;

        System.out.println("=== Welcome to the Online Quiz App ===\n");

        // Loop through questions
        for (Question q : quiz) {
            System.out.println(q.question);
            for (String option : q.options) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (A/B/C/D): ");
            char userAnswer = sc.next().toUpperCase().charAt(0);

            if (userAnswer == q.correctAnswer) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer is: " + q.correctAnswer + "\n");
            }
        }

        // Final score
        System.out.println("=== Quiz Finished ===");
        System.out.println("Your Score: " + score + " out of " + quiz.size());

        sc.close();
    }
}