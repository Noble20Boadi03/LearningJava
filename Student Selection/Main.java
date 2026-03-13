import java.util.Scanner;


public class Main{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        Scanner scName = new Scanner(System.in);
        Scanner scAge = new Scanner(System.in);


        System.out.println("How many students are there:");
        int stNum = scan.nextInt();  

        String[] stName = new String[stNum];
        int[] stAge = new int[stNum];

        for(int i = 0; i < stNum ; i++){
            System.out.println("Enter name:");
            stName[i] = scName.nextLine();
            System.out.println("Enter Age:");
            stAge[i] = scAge.nextInt();
        }

        for(int i = 0; i < stNum; i++){
            if(stAge[i] > 15){
                System.out.println(stName[i] + "U are an elligible voter");
            }
            else{
                System.out.println(stName[i] + "U are under age");
            }
        }
        scAge.close();
        scName.close();
        scan.close();
    }
}