import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter your message");
        String Passage = scan.nextLine();
        Passage = Passage.trim();
        int count = 0;

        if (Passage.length() == 0) {
            count = 0;
        }
        else{
            count++;

           for(int i = 0; i < Passage.length(); i++){
               
            if(Passage.charAt(i) == ' ' && Passage.charAt(i + 1) != ' ') {
                count ++;
            }
        }
            }
            System.out.println("The number of words is = to " + count);
        scan.close();
    }
}