import java.io.IOException;
import java.util.Scanner;
public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws InterruptedException, IOException {
        //variables
        String[][] quiz;
        String guess;
        int points;
        boolean answer, play = true;

        //welcome message
        welcome();
        do{
            points = 0;
            quiz = questionAnswer();
            
            for(int i = 0; i < quiz[0].length; i++){
                //question 
                System.out.println(quiz[0][i]);
                //options
                System.out.println(quiz[1][i]);
                //get user guess
                System.out.print("Enter the answer: ");
                guess = scanner.nextLine().trim().toLowerCase();
                //check guess
                answer = rightAnswer(i, guess);
                if(answer){
                    System.out.println("Correct!");
                    points++;
                }
                else{
                    System.out.println("Incorrect.");
                }
                System.out.println();
            }
            clearScreen();
            //win or (lose + score) 
            if (points == 8){
                //win
                System.out.println("You won!\nCongratulations!");
                System.out.println("Do you want to play again? (Y/N)");
                play = scanner.nextLine().toUpperCase().contains("Y");
            }
            else{
                //lose
                System.out.println("Too bad!\nYou lose!");
                System.out.printf("Your score was %d\n", points);
                System.out.println("You can get a better score, want to play again? (Y/N)");
                play = scanner.nextLine().toUpperCase().contains("Y");
            }
            clearScreen();
        }while(play);
            
    
        scanner.close();
    }
    static void clearScreen() throws InterruptedException, IOException{
        //variables
        //get the OS
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")){
            //for Windows:
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        }
        else{
            //for Linux or macOS
            new ProcessBuilder("sh", "-c","clear").inheritIO().start().waitFor();
        }
    }
    static String[][] questionAnswer(){
        //setting questions
        String[] question = {"1. Which animal has the strongest bite force relative to its size?",
                            "2. What is the largest land animal in the world?",
                            "3. Which animal species is known to have three hearts?",
                            "4. Which animal can regenerate lost limbs?",
                            "5. What type of animal is the blue whale?",
                            "6. Which bird is capable of mimicking human speech most accurately?",
                            "7. Which animal uses echolocation to navigate and hunt?",
                            "8. What is a crepuscular animal? An example of this type of animal:"
        };
        //setting answer options
        String[] answer = {"a) Lion\nb) Great white shark\nc) Hippopotamus\nd) Tasmanian devil",
                           "a) Rhinoceros\nb) African elephant\nc) Asian elephant\nd) Giraffe",
                           "a) Dolphin\nb) Octopus\nc) Shark\nd) Crocodile",
                           "a) Frog\nb) Salamander\nc) Snake\nd) Lizard",
                            "a) Fish\nb) Reptile\nc) Mammal\nd) Amphibian",
                            "a) Crow\nb) Parrot\nc) Sparrow\nd) Owl",
                            "a) Hawk\nb) Bat\nc) Eagle\nd) Penguin",
                            "a) Sleeps during twilight; owls\nb) Become active at dawn and dusk; cats\nc) Eat during twilight; deer\nd) Animals that eat meat; shark"

        };
        //putting questions and answer together
        String[][] quiz = {question, answer};
        
        //return the 2d array with question+answer and the array with the right answer
        return quiz;
    }
    static boolean rightAnswer(int question, String guess){
        //variable
        boolean correctOrNot;
        String rightAnswer, rightLetter, rightText;

        //setting the right answers
        String[] rightAnswers = {"d) tasmanian devil","b) african elephant","b) octopus",
                                "b) salamander","c) mammal","a) crow","b) bat", "b) become active at dawn and dusk; cats"};
        
        //to check if user use just the letter or just the answer
        rightAnswer = rightAnswers[question].toLowerCase();
        rightLetter = rightAnswer.substring(0, 1);
        rightText = rightAnswer.substring(3);

        //checking if guess == rightAnswer
        if(guess.equals(rightAnswer)||guess.equals(rightLetter)||guess.equals(rightText)){
            correctOrNot = true;
        }
        else{
            correctOrNot = false;
        }

        return correctOrNot;
    }
    static void welcome(){
        String gameName = "Animal Quiz Game";
        String rule = "You need to answer 8 questions about animals and get them all right to win!";
        String start = "Let's start!";
        System.out.println("=".repeat(80));
        System.out.printf("%45s\n", gameName);
        System.out.println("=".repeat(80));
        System.out.printf("%s\n", rule);
        System.out.printf("%43s\n", start);
        System.out.println("-".repeat(80));
        System.out.println();
    }
}
