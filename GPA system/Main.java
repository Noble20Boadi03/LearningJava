

public class Main{
public static void main(String[] args){
    
        Student Andy = new Student("Andy");

        Andy.add("Mathematics", 'B');
        Andy.add("Chemistry", 'A');
        Andy.add("Physics", 'C');
        Andy.add("English", 'C');

        System.out.println("\n");
        System.out.println("Courses taken " + Andy.getCourses());
        System.out.println(Andy.getName() + "'s GPA will be "+ Andy.getGpa());

    }
}
