import java.util.*;


public class OnlineExamSystem {
    static Scanner sc = new Scanner(System.in);
    static  User currentUser;

    static List<Question> question = new  ArrayList<>();
    public static void main(String[] args) {
        //Dummy user
        User user = new User("admin", "1234");

        // Add question
        question.add(new Question("Capital of India?", new String[]{"Delhi", "Mumbai", "kolkata", "Chennai"}, 0));
        question.add(new Question("2 + 2 = ?", new String[]{"3", "4", "5", "6"}, 1));

        //Login
        if(login(user)){
            menu(user);

        } else {
            System.out.println("Invalid login!");

        }
    }
    // Login function
    static  boolean  login(User user){
        System.out.println("=====LOGIN =====");
        System.out.print("Username: ");
        String uname = sc.next();
        System.out.print("Password: ");
        String pass =  sc.next();

        if(user.username.equals(uname) && user.password.equals(pass)){
            currentUser = user;
            System.out.println("login Successfull");
            return true;  
        }
        return false;

    }
    //Menu
    static void menu(User user){
        int choice;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Start Exam"); 
            System.out.println("2. Update profile"); 
            System.out.println("3. Enter logout"); 

            System.out.println("Enter Choice:"); 
            choice = sc.nextInt();

            switch(choice){
                case 1:
                    startExam();
                     break;
                case 2:
                    updateProfile(user);
                    break;
                case 3:
                    System.out.println("Logged out successfull!");
                    break;
            }

        }  while (choice  != 3);
    }
    //Update profile
    static void  updateProfile(User user){
        System.err.print("Enter New Password!");
        String newPass = sc.next();
        user.password = newPass;
        System.out.println("Password Updated Successfully!");
    }
    // Timer
    static void startExam(){
        System.out.println("\n===== EXAM STARTED =====");
        int score = 0;
        long startTime = System.currentTimeMillis();
        long endTime =startTime + (60 * 1000);
        for (int i = 0; i < question.size(); i++) {
            if (System.currentTimeMillis() > endTime){
                System.out.println("\nTime Up! Auto Submitting...");
                break;
             }
            Question q = question.get(i);
            System.out.println("\nQ" + (i + 1) + ": " + q.question);

            for(int j =0; j < q.options.length; j++){
                System.out.println((j + 1) + ". " + q.options[j]);
            }
            System.out.print("Your Answer:");
            int ans = sc.nextInt() - 1;
            if(ans == q.correctAnswer){
                score++;
            }   
        }
        System.out.println("\nExam Submitted!");
        System.out.println("Your Score: " + score);
    }
    
}
// User class
class  User {
    String username;
    String password;

    User(String u, String p) {
        username = u;
        password = p;

    }   
}
//Question class
class Question{
    String question;
    String[] options;
    int correctAnswer;

    Question(String q, String[] opt, int Ans) {
        question = q;
        options = opt;
        correctAnswer = Ans;
    }
    
}
