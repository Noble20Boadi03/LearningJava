import java.util.ArrayList;

public class Student {
    private String name;
    private ArrayList<String> Courses;
    private ArrayList<Character> Score;

    public Student(String n){
        name = n;
        Courses = new ArrayList<String>();
        Score = new ArrayList<Character>();
    }

    public String getName(){
        return name;
    }

    public void add(String c, Character g){
        Courses.add(c);
        Score.add(g);
    }

    public ArrayList<String> getCourses(){
        return Courses;
    }


    public Double getGpa(){
        double total = 0.00;
        for(char s : Score){
            switch(s){
                case 'A':
                total += 4.0;
                break;
                case 'B':
                total += 3.0;
                break;
                case 'C':
                total += 2.0;
                break;
                case 'D':
                total += 1.0;
                break;
                case 'F':
                total += 0.0;
                break;
            }
        }
        return total/Score.size();
    }

}
