import java.util.Scanner;

class Main{
    public static void main(String[] args) {
        guessingNumberGame();
    }

    public static void guessingNumberGame(){
        Scanner sc = new Scanner(System.in);

        int number = 1 + (int)(100 * Math.random());

        int attempts = 5;

        System.out.println("A number is chosen between 1 and 100.");
        System.out.println("You have " + attempts + " attempts to guess the correct number.");

        for(int i = 0; i < attempts ; i++){
            System.out.println("Enter your guess: ");
            int guess = sc.nextInt();

            if(guess == number){
                System.out.println(" Congratulations! You guessed the correct number.");
                sc.close();
            } else if(guess < number){
                System.out.println("The number is greater than " + guess);
            }else{
                System.out.println(" The number is less than " + guess);
            }
        }

        System.out.println("You've exhausted all attempts. The correct number was: " + number);
        sc.close();
    }
}