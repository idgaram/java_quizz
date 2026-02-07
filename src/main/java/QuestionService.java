import java.util.Scanner;

public class QuestionService {

    Question[] questions = new Question[5];
    int score = 0;

    Scanner scanner;

    public QuestionService() {
        this(new Scanner(System.in));
    }

    public QuestionService(Scanner scanner) {
        this.scanner = scanner;
        initQuestions();
    }

    private int readAnswer(Scanner scanner){
        while (true){
            System.out.print("Your answer (1-4): ");
            String input = scanner.nextLine();

            try{
                int reply = Integer.parseInt(input);

                if (reply >=1 && reply <=4){
                    return reply;
                }

                System.out.println("Answer must be between 1 and 4");

            } catch(NumberFormatException e){
                System.out.println("Invalid input. Please enter a number.");
            }
        }

    }


    /**
     * defining questions
     */

    private void initQuestions() {
        questions[0] = new Question(1, "WHAT1", new String[]{"java", "cpp", "csharp", "python"}, 1);
        questions[1] = new Question(2, "What2", new String[]{"java", "cpp", "csharp", "python"}, 2);
        questions[2] = new Question(3, "What3", new String[]{"java", "cpp", "csharp", "python"}, 3);
        questions[3] = new Question(4, "What4", new String[]{"java", "cpp", "csharp", "python"}, 4);
        questions[4] = new Question(5, "What5", new String[]{"java", "cpp", "csharp", "python"}, 4);
    }

    public void displayQuestions() {
        /**
         * the game begins
         first - checking for user status
         */


        System.out.println("Hello welcome to the quizz !");


        while (true) {

            System.out.println("type exit to close the quizz");
            System.out.print("Are you admin or player ? : ");

            String userStatus = scanner.nextLine().toUpperCase();

            if(userStatus.equalsIgnoreCase("EXIT")){
                System.out.println("thank you for coming bye");
                scanner.close();
                break;
            }

//      actions if user is admin


            if (userStatus.equals("ADMIN")) {
                System.out.println("you are admin");
                System.out.println("i don't care for making the most advanced quizz in the world");
                System.out.println("so you get to answer 5 questions with 4 possible answers each");
                System.out.println("and choose the correct answer among them");

                for (int i = 0; i < 5; i++) {

                    while (true) {
                        System.out.println("input question number " + (i + 1) + ":");
                        String input = scanner.nextLine();

                        if (!input.isEmpty()) {
                            questions[i].setQuestion(input);
                            break;
                        }

                        System.out.println("enter an answer");
                    }

                    String[] options = new String[4];
                    for (int j = 0; j < 4; j++) {
                        System.out.println("input option number " + (j + 1) + ":");
                        options[j] = scanner.nextLine();
                    }
                    questions[i].setOpts(options);

                    while (true) {
                        System.out.print("input the question's correct answer: ");
                        String input = scanner.nextLine();

                        try {
                            int reply = Integer.parseInt(input);

                            if (reply >= 1 && reply <= 4) {
                                questions[i].setAnswer(reply);
                                break;
                            }

                            System.out.println("Answer must be between 1 and 4");

                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input. Please enter a number.");
                        }
                    }
                }
            }

//      actions if user is player

            else if (userStatus.equals("PLAYER")) {
                score = 0; // Reset score for new game
                for (int i = 0; i < 5; i++) {
                    System.out.println("lets get started then ! here is question n°" + i + "  :");
                    System.out.println(questions[i].getQuestion());
                    for (int j = 0; j < 4; j++) {
                        System.out.print((j + 1) + ". " + questions[i].getOption(j) + "\n");
                    }

                    int reply = readAnswer(scanner);

                    if (reply == questions[i].getAnswer()) {
                        score++;
                        System.out.println("Correct ! your score is : " + score + "/" + (i + 1));
                        System.out.println("--------------------------------------");
                    } else {
                        System.out.println("Incorrect ! your score is : " + score + "/" + (i + 1));
                        System.out.println("--------------------------------------");
                    }
                }
                System.out.println("Your final score is : " + score + "/5");
//                scanner.close();

//      actions if user didn't input proper user status

            } else {
                System.out.println("you must input correct user status");
            }

        }

    }
}
