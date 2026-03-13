public class DecisionNloopingConstructs {
    public static void main(String[] args){

        int age = 18;

        if(age>=18){
            System.out.println("You are " + age);
        }
        else{
            System.out.println("You fucking liar");
        }


        String day = "Friday";

        switch(day){
            case "Sunday": System.out.println("sunday");
            break;
            case "Monday": System.out.println("monday");
            break;
            case "Tuesday": System.out.println("tuesday");
            break;
            case "Saturday": System.out.println("saturday");
            break;
            case "Friday": System.out.println("friday");
            break;
            default: System.out.println("that is not an error");
        }

          String[][] cars = new String[3][3];

          cars[0][0] = "bently";
          cars[0][1] = "audi";
          cars[0][2] = "ferrari";
          cars[1][0] = "lambo";
          cars[1][1] = "astmartn";
          cars[1][2] = "porsch";
          cars[2][0] = "bugati";
          cars[2][1] = "dodge";
          cars[2][2] = "maybac";

          for(int i=0; i<cars.length; i++){
            System.out.println();
            for(int j=0; j<cars.length; j++){
                System.out.print(cars[i][j] + "  ");
            }
          }

    }
}
