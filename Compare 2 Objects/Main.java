

public class Main{
    public static void main(String[] args){

        Student sarah = new Student("Sarah");

        sarah.addScores("Physics", 76);
        sarah.addScores("Maths", 16);
        sarah.addScores("Algorithm", 79);

        Student lesle = new Student("Lesle");

        lesle.addScores("Physics", 96);
        lesle.addScores("Maths", 16);
        lesle.addScores("Algorithm", 79);

        if(sarah.compareTo(lesle) > 0){
            System.out.println(sarah.getName() + " gets a higher total mark");
        }
        else if(sarah.compareTo(lesle) < 0){
            System.out.println(lesle.getName() + " gets a higher total mark");
        }
        else{
            System.out.println(" Both students get the same total mark");
        }
        
    }
}