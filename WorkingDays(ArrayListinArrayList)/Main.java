import java.util.ArrayList;

public class Main{
    public static void main(String[] args){


        ArrayList<String> DayNames = new ArrayList<String>();

        DayNames.add("Monday");
        DayNames.add("Tuesday");
        DayNames.add("Wednesday");
        DayNames.add("Thursday");
        DayNames.add("Friday");

        ArrayList<ArrayList<String>> Days = new ArrayList<ArrayList<String>>();

        ArrayList<String> Monday = new ArrayList<String>();
        ArrayList<String> Tuesday = new ArrayList<String>();
        ArrayList<String> Wednesday = new ArrayList<String>();
        ArrayList<String> Thursday = new ArrayList<String>();
        ArrayList<String> Friday = new ArrayList<String>();

        Monday.add("Alice");
        Days.add(Monday);
        Tuesday.add("Stacy");
        Days.add(Tuesday);
        Wednesday.add("Alice");
        Wednesday.add("Stacy");
        Wednesday.add("Duran");
        Days.add(Wednesday);
        Thursday.add("Duran");
        Days.add(Thursday);
        Friday.add("Duran");
        Days.add(Friday);

        getShifts(Days,"Duran",DayNames);
    }
        //get their inividual days of work

        //get all the days of work
        public static void getShifts(ArrayList<ArrayList<String>> roster, String name,ArrayList<String> DaNa){
        int dayIndex = 0;
        for(ArrayList<String> arrli : roster){
        
                if(arrli.contains(name)){
                    System.out.println(DaNa.get(dayIndex));
                }
                dayIndex++;
            }
           
        }
    
    

}