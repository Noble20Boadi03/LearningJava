import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        System.out.println("Hello dear customer" + "\n" + "What will you like to get today");
        System.out.println("Car   Bus   Truck   Motorcycle");
        String VehicleType = scan.nextLine();
        Integer Premium = 0;

    
            switch(VehicleType) {
            case "Car":
            Premium = 250000;
            break;

            case "Bus":
            Premium = 180000;
            break;

            case "Truck":
            Premium = 200000;
            break;

            case "Motorcycle":
            System.out.println("Which type of EP?");
            System.out.println("1.Low EP  2.Medium EP  3.High EP");
            String EPType = scan.nextLine();
            int Type = Integer.parseInt(EPType);

            switch (Type) {
                case 1:
                Premium = 100000;
                    break;
                case 2:
                Premium = 150000;
                    break;
                case 3:
                Premium = 200000;
                    break;

                default:
                System.out.println("Unknown mortocycle");
                    
            }
            break;

            default:
                System.out.println("Unknown Vehiclecle");
        }
        scan.close();

                System.out.println("Purchase amount will cost " + Premium);
    }
   
}

