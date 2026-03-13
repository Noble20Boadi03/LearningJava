import java.util.Random;
import java.util.Scanner;

public class math {
    public static void main(String[] args){

     double x = 3.14;
     double y = 10;
     
     Scanner scanner = new Scanner(System.in);

     double m = Math.ceil(x);
     double n = Math.floor(x);
     double o = Math.abs(x);
     double p = Math.max(x, y);

     System.out.println(m);
     System.out.println(n);
     System.out.println(o);
     System.out.println(p);

     System.out.println("Enter value for Opposite");
     double a = scanner.nextDouble();

     System.out.println("Enter value for Adjacent");
     double b = scanner.nextDouble();


     double q = Math.sqrt((a*a)+(b*b));
     System.out.println(q);

     //Displaying random numbers
     Random random = new Random();

     int w = random.nextInt(6);
     System.out.println(w);
     
     scanner.close();

    }
}
