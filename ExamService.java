import java.util.*;

public class ExamService {
    private List<Question> questions;
    private Map<String, Integer> results;

    public ExamService() {
        questions = new ArrayList<>();
        results = new HashMap<>();
        initializeQuestions();
    }

    private void initializeQuestions() {
        questions.add(new Question("What is the capital of France?", new String[]{"Paris", "London", "Berlin", "Madrid"}, 0));
        questions.add(new Question("What is 2 + 2?", new String[]{"3", "4", "5", "6"}, 1));
        questions.add(new Question("What is the largest planet?", new String[]{"Earth", "Mars", "Jupiter", "Saturn"}, 2));
        questions.add(new Question("What is the color of the sky?", new String[]{"Red", "Blue", "Green", "Yellow"}, 1));
        questions.add(new Question("What is 10 * 10?", new String[]{"100", "200", "50", "20"}, 0));
        questions.add(new Question("What is the capital of Japan?", new String[]{"Tokyo", "Kyoto", "Osaka", "Hiroshima"}, 0));
        questions.add(new Question("What is the square root of 16?", new String[]{"2", "4", "6", "8"}, 1));
        questions.add(new Question("What is the chemical symbol for water?", new String[]{"H2O", "CO2", "O2", "N2"}, 0));
        questions.add(new Question("What is 5 - 3?", new String[]{"1", "2", "3", "4"}, 1));
        questions.add(new Question("What is the capital of India?", new String[]{"Delhi", "Mumbai", "Kolkata", "Chennai"}, 0));
    }

    public void startExam(User user) {
        Scanner scanner = new Scanner(System.in);
        List<Question> examQuestions = new ArrayList<>(questions);
        Collections.shuffle(examQuestions);

        int score = 0;
        long startTime = System.currentTimeMillis();
        long timeLimit = 5 * 60 * 1000; // 5 minutes

        System.out.println("Exam started. You have 5 minutes.");
        for (int i = 0; i < examQuestions.size(); i++) {
            Question q = examQuestions.get(i);
            System.out.println("\nQuestion " + (i+1) + ": " + q.getQuestion());
            for (int j = 0; j < q.getOptions().length; j++) {
                System.out.println((j+1) + ". " + q.getOptions()[j]);
            }
            System.out.print("Your answer (1-4): ");
            try {
                int answer = scanner.nextInt() - 1;
                if (answer >= 0 && answer < 4 && answer == q.getCorrectAnswer()) {
                    score++;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Skipping question.");
                scanner.nextLine(); // consume invalid input
            }
            // Check time
            if (System.currentTimeMillis() - startTime > timeLimit) {
                System.out.println("Time's up!");
                break;
            }
        }

        results.put(user.getUsername(), score);
        displayResult(user, score, examQuestions.size());
    }

    private void displayResult(User user, int score, int total) {
        System.out.println("\n--- Exam Result ---");
        System.out.println("Total Questions: " + total);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " + (total - score));
        System.out.println("Final Score: " + score + "/" + total);
    }

    public void viewResult(User user) {
        if (results.containsKey(user.getUsername())) {
            int score = results.get(user.getUsername());
            System.out.println("Last Score: " + score + "/" + questions.size());
        } else {
            System.out.println("No result found. Take an exam first.");
        }
    }
}