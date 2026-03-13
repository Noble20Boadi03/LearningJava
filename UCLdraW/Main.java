import java.util.Random;
import java.util.Arrays;

public class Main{
    public static void main(String[] args){

        Random rand = new Random();
        boolean isRepeated = false;

        int[] slot = new int[6];
        int randomNum = 0;


        for(int i = 0; i<slot.length; i++){
            
        do{
            isRepeated = false;
            
            randomNum = rand.nextInt(49)+1;
            for(int drawBox = 0; drawBox<slot.length; drawBox++){
                if(slot[drawBox] == randomNum){
                    isRepeated = true;
                    break;
                }
            }
        }while(isRepeated);

        slot[i] = randomNum;
        }
        Arrays.sort(slot);

        System.out.println("The numbers drawn is: ");
        for(int j = 0; j<slot.length; j++){
            System.out.print(slot[j] + " ");
        }
    }
}