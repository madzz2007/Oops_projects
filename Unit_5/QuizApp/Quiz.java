import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

class Question {
    private String question;
    private String[] options;
    private int correctAnswer;

    public Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public String getQuestion() { return question; }
    public String[] getOptions() { return options; }
    public int getCorrectAnswer() { return correctAnswer; }
}

class QuizService {
    private List<Question> questions;
    private int score = 0;

    public QuizService(List<Question> questions) {
        this.questions = questions;
    }

    public Question getQuestion(int index) {
        return questions.get(index);
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public void checkAnswer(int index, int selected) {
        if (questions.get(index).getCorrectAnswer() == selected) {
            score++;
        }
    }

    public int getScore() {
        return score;
    }
}

class QuizTimer extends Thread {
    private int time;
    private boolean timeUp = false;

    public QuizTimer(int time) {
        this.time = time;
    }

    public void run() {
        try {
            while (time > 0) {
                System.out.println("Time left: " + time + " sec");
                Thread.sleep(1000);
                time--;
            }
            timeUp = true;
            System.out.println("Time's up!");
        } catch (InterruptedException e) {
        }
    }

    public boolean isTimeUp() {
        return timeUp;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
                "Capital of India?",
                new String[]{"1. Delhi", "2. Mumbai", "3. Chennai", "4. Kolkata"},
                1));

        questions.add(new Question(
                "2 + 2 = ?",
                new String[]{"1. 3", "2. 4", "3. 5", "4. 6"},
                2));

        questions.add(new Question(
                "Java is?",
                new String[]{"1. Language", "2. Animal", "3. Car", "4. City"},
                1));

        QuizService service = new QuizService(questions);

        System.out.println("===== QUIZ START =====");

        for (int i = 0; i < service.getTotalQuestions(); i++) {

            Question q = service.getQuestion(i);

            System.out.println("\n" + q.getQuestion());
            for (String opt : q.getOptions()) {
                System.out.println(opt);
            }

            QuizTimer timer = new QuizTimer(10);
            timer.start();

            System.out.print("Enter your answer (1-4): ");
            int answer = sc.nextInt();

            timer.interrupt();

            if (!timer.isTimeUp()) {
                service.checkAnswer(i, answer);
            } else {
                System.out.println("You ran out of time!");
            }
        }

        System.out.println("\nYour Score: " + service.getScore() + "/" + service.getTotalQuestions());

        sc.close();
    }
}