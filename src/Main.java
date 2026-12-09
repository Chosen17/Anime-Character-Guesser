import java.util.Random;
import java.util.Scanner;

public class Main {


    public static void displayWelcome(){

        System.out.println("================= ANIME GUESSER!!!! =================");
        System.out.println("What is your name?");



    }

    public static void greetPlayer(String name){


        System.out.println("Welcome " + name + " to this anime guesser program");
    }

    public static double calculateAccuracy(int playerScore, int totalRounds){
        double accuracy = (double) playerScore/totalRounds * 100;
        return accuracy;






    }
    public static void main(String[] args){

        Random random = new Random();




        Scanner scanner = new Scanner(System.in);






        displayWelcome();
        String name = scanner.nextLine();
        greetPlayer(name);





        System.out.println("where you give me your favourite anime and I ask you questions about certain characters which you have to guess who i am speaking about.");


        System.out.println("What is your favourite anime currently");
        String favAnime = scanner.nextLine();

        System.out.println("What is your favourite anime character?");
        String favChar = scanner.nextLine();

        System.out.println();

            System.out.println("How many rounds would you like to play?");


            while(!scanner.hasNextInt()){
                System.out.println("This is not a valid input");
                scanner.nextLine();

                System.out.println("How many rounds would you like to play");



            }

            int totalRounds = scanner.nextInt();
            scanner.nextLine();


        System.out.println("\n========PLAYER PROFILE========");
        System.out.println("Name: " + name);
        System.out.println("Favourite Anime: " + favAnime);
        System.out.println("Favourite Anime Character: " + favChar);
        System.out.println();
        System.out.println("Rounds Chosen: " + totalRounds);




        String[] characters = {
                "Goku",
                "Ichigo",
                "Yusuke",
                "Dai",
                "Luffy",
                "Naruto",
                "Tarble"
        };





        String[][] animeClues = {
                {"I am a saiyan", "in my 20s my power level was around 8000", "I am married to a princess"},
                {"I only recently have been using my true power", "I am the strongest of the big three", "My dad gave up something important"},
                {"I used to not give it my all", "I once used my life energy to win a fight", "My special move is the rei-gun"},
                {"I am the son of a dragon", "I was taught by the hero", "i wield the dragon crest"},
                {"I am the son of dragon", "I have the strongest will", "i carry the will of D"},
                {"I am the son of a alien", "I broke the cycle of reincaranation", "I am a Jinjuriki"},
                {"I am a saiyan", "My planet was destroyed at the hands of Freezer", "And I haven't seen my older brother in a long time"}


        };


        int score = 0;
        double accuracy = 0;

        boolean [] selected = new boolean[characters.length];


        while (totalRounds > characters.length || totalRounds <= 0){
            System.out.println("THE SELECTED ROUNDS IS NOT VALID PLEASE SELECTED BETWEEN 1 - " + characters.length);
            System.out.println("How many round would you like to play?");

            while(!scanner.hasNextInt()) {

                System.out.println("This is not a valid input");
                scanner.nextLine();

                System.out.println("How many round would you like to play?");

            }



            totalRounds = scanner.nextInt();
            scanner.nextLine();

            }









        System.out.println("\nYou have selected " + totalRounds + " rounds");



        for (int round = 1; round <= totalRounds; round ++) {

            System.out.println();

            System.out.println("======= Round" + (round) + " =======");


            System.out.println("\nHere are the potential characters it could be");

            int randomIndex = random.nextInt(characters.length);

            while (selected[randomIndex]) {

                randomIndex = random.nextInt(characters.length);

                System.out.println("DEBUG - Duplicate detected: " + characters[randomIndex]);

            }
                selected[randomIndex] = true;
                System.out.println(java.util.Arrays.toString(selected));


                for (int i = 0; i < characters.length; i++) {
                    System.out.println((i + 1) + ": " + characters[i]);
                }


                System.out.println();

                for (int i = 0; i < animeClues[randomIndex].length; i++) {
                    System.out.println("Clue " + (i + 1) + ": " + animeClues[randomIndex][i]);
                }


                System.out.println("Please enter your answer.");
                String playerGuess = scanner.nextLine().trim();

                String correctAns = characters[randomIndex];


                if (playerGuess.equalsIgnoreCase(correctAns)) {
                    System.out.println("Correct!!!");
                    score++;


                } else {
                    System.out.println("Incorrect");
                }

                System.out.println("Current Score: " + score);


            }




        double result = calculateAccuracy(score, totalRounds);
        System.out.println();
        System.out.println(" ======= Final Score =======");
        System.out.println(score +"/" + totalRounds);
        System.out.println();
        System.out.println("===== Accuracy =====");
        System.out.printf("%.2f%%%n",result);







        scanner.close();








    }
}
