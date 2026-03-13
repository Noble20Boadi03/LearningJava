import java.util.ArrayList;

public class Student implements Comparable<Student> {
    
    private int score = 0;
    private String name;
    private ArrayList<String> subject;
    private ArrayList<Integer> marks;
    

    public Student(String name){
        this.name = name;
        subject = new ArrayList<>();
        marks = new ArrayList<>();
    }

    public void addScores(String sub, int mark){
        this.subject.add(sub);
        this.marks.add(mark);
        this.score += mark;
    }

    // public int compareTo(Student other){
    //     if (this.score > other.score) return 1;
    //     if (this.score == other.score) return 0;
    //     else return -1;
    // } 

    public int compareTo(Student other){
        return Integer.compare(this.score, other.score);
    } 

    public String getName(){
        return this.name;
    }
}
