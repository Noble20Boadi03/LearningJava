import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter your statement:");
        String sentence = scan.nextLine();

        Statement statement = new Statement(sentence);

        String word = "the";
        System.out.println("The word " + word + " occurs: " + statement.getCount(word) + " times");

        scan.close();
    }
}