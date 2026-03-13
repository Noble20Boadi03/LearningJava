import java.time.LocalDate;

class HelloWorld {
    public static void main(String[] args){
        User user = new User();

        user.name = "Noble Boadi";
        user.birthDay = LocalDate.parse("2003-08-31");

        Book book = new Book();

        book.title = " Game of Thrones";
        book.author = " Billy Gilmore";

        user.borrow(book);

        System.out.printf("%s was born on %s and he is now %d years old. \n ", user.name, user.birthDay.toString(), user.age());

        System.out.printf("%s has borrowed these books: %s  \n ", user.name, user.books.toString());

      
    }
}

































/**
//  import java.util.Scanner;


 class Tuts{
     public static void main(String[] args){

//Using relational data types

         int age = 45;

         System.out.println(age >= 18 && age <= 40);

//Incresing and reducing values  

         int num = 37;
         num ++;

         System.out.println(num);
         System.out.println(--num);

//Using (new String)
       
         String name1 = "Liam";
         String name2 = "Liam";

         System.out.println(name1 == name2);

         String mom1 = new String("Belinda");
         String mom2 = new String("Belinda");

         System.out.println(mom1 == mom2);
     }
    }

//Tricks
        
         String favFood = "Jollof and Chicken";

         System.out.println(favFood.length());
         System.out.println(favFood.isEmpty());
         System.out.println(favFood.toUpperCase());
         System.out.println(favFood.toLowerCase());
         System.out.println(name1.equals(name2));
         System.out.println(favFood.replace("Jollof", "Fufu"));
         System.out.println(favFood.contains("Jollof"));
         System.out.println(favFood.contains("Fugvjhbkjl;'fu"));


 //Taking input
  
         Scanner fFB =new Scanner(System.in); 
         Scanner scan = new Scanner(System.in);

         System.out.print("Who is your favourit Footballer?  ");
         String name = fFB.nextLine();
         System.out.print("How many goals?  ");
         int goals = fFB.nextInt();
         fFB.nextLine();

         System.out.println(name);
         System.out.println(goals + " goals");


 //If ElseIf Else Loop


         System.out.print("Enter DownPay: ");
         int downPay = scan.nextInt();
         scan.nextLine();

         System.out.print("Enter Total: ");
         int total = scan.nextInt();
         scan.nextLine();

         System.out.print("Operation: ");
         String operation = scan.nextLine();

         if (operation.equals("sum")){
             System.out.print(downPay + total);
         } else if (operation.equals("sub")) {
             System.out.println(total - downPay);
         } else if (operation.equals("multiplication")) {
             System.out.println(total * downPay);
         } else {
             System.out.println("Invalid Input");
         }

         fFB.close();
         scan.close();
     }

     }
     **/
