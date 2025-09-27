import java.util.*;

class User {
    String username;
    String password;

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    boolean login(String user, String pass) {
        return username.equals(user) && password.equals(pass);
    }

    void updateProfile(String newUser, String newPass) {
        username = newUser;
        password = newPass;
        System.out.println("Profile updated successfully!");
    }
}

class Quiz {
    String[] questions = {
            "Q1. Java is a _______? \n1) Language  2) OS  3) Database",
            "Q2. JVM stands for? \n1) Java Virtual Machine 2) Java Very Much 3) Java Value Method"
    };
    int[] answers = {1, 1}; // correct answers

    void startQuiz(Scanner sc, int timeLimitSeconds) {
        int score = 0;
        long startTime = System.currentTimeMillis();
        for (int i = 0; i < questions.length; i++) {
            long currentTime = System.currentTimeMillis();
            if ((currentTime - startTime) / 1000 >= timeLimitSeconds) {
                System.out.println("\nTime over! Auto-submitting...");
                break;
            }
            System.out.println(questions[i]);
            System.out.print("Your answer: ");
            int ans = sc.nextInt();
            if (ans == answers[i]) score++;
        }
        System.out.println("Quiz over! Your score: " + score + "/" + questions.length);
    }
}

public class MCQSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User user = new User("student", "1234");

        System.out.println("Welcome to Online MCQ Quiz!");

        // Login
        System.out.print("Enter username: ");
        String uname = sc.next();
        System.out.print("Enter password: ");
        String pwd = sc.next();

        if (!user.login(uname, pwd)) {
            System.out.println("Invalid login!");
            return;
        }
        System.out.println("Login successful!");

        // Menu
        int choice;
        do {
            System.out.println("\n1. Update Profile/Password\n2. Start Quiz\n3. Logout");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter new username: ");
                    String newUser = sc.next();
                    System.out.print("Enter new password: ");
                    String newPass = sc.next();
                    user.updateProfile(newUser, newPass);
                    break;
                case 2:
                    Quiz quiz = new Quiz();
                    System.out.println("Quiz started! You have 30 seconds to complete.");
                    quiz.startQuiz(sc, 30); // 30 seconds timer
                    break;
                case 3:
                    System.out.println("Logged out. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 3);
    }
}