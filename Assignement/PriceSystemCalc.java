import java.util.Scanner;

class Main {   
    public static void main(String[] args){

        
        Scanner fN = new Scanner(System.in);
        Scanner lN = new Scanner(System.in);
        Scanner pN = new Scanner(System.in);
        Scanner aD = new Scanner(System.in);
        Scanner rS = new Scanner(System.in);

        char rsp;


        do{        

        System.out.println("What is your Firstname: ");
        String Firstname = fN.nextLine();

        System.out.println(" \n ");
        System.out.println("What is your Lastname: ");
        String Lastname = lN.nextLine();

        System.out.println(" \n ");
        System.out.println("What is your address: ");
        String Address = aD.nextLine();

        System.out.println(" \n ");
        System.out.println("Phone number: ");
        String Phone = pN.nextLine();

        System.out.println(" \n ");
        System.out.println("item purchased: ");
        String Items = lN.nextLine();

        System.out.println(" \n ");
        System.out.println("Unit price of items purchased: ");
        float Price = pN.nextFloat();

        System.out.println(" \n ");
        System.out.println("Quantity of items purchased: ");
        int Quantity = rS.nextInt();
        
        
        float Amount = Quantity*Price;

        

        System.out.println("Firstame: " + Firstname);
        System.out.println("Lastname: " + Lastname);
        System.out.println("Address: " + Address);
        System.out.println("Phone number: " + Phone);
        System.out.println("Item purchased: " + Items);
        System.out.println("Unit Price: " + Price);
        
        System.out.println("Quantity of item purchased: " + Quantity);
        
        System.out.println("Total to pay is GHS" + Amount );

               System.out.println("Please do you wish to start over?(Y/N)");
                   rsp = lN.next().charAt(0);
} while(rsp == 'y' || rsp =='Y');
        
        fN.close();
        pN.close();
        lN.close();  
        aD.close();
        rS.close();


}
}