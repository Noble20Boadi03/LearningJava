
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;

public class User2 {
    private String name;
    private LocalDate birthDay;
    private ArrayList<Book2> books = new ArrayList<Book2>();

    User2(String name, String birthDay){
        this.name = name;
        this.birthDay = LocalDate.parse(birthDay);
    }

    public String getName(){
        return this.name;
    }
    
    public String getBirthDay(){
        return this.birthDay.toString();
    }


    public void borrow(Book2 book) {
        this.books.add(book);
    }

    public String borrowedBooks(){
        return this.books.toString();
   }

    public int age() {
        int age = Period.between(this.birthDay, LocalDate.now()).getYears();

        return age;
    }
}

































// import java.util.ArrayList;
// import java.util.Comparator;

// class tuts2 {
//     public static void main(String[] args){
//         ArrayList<Integer> numbers = new ArrayList<Integer>();

//         numbers.add(1);
//         numbers.add(2);
//         numbers.add(3);
//         numbers.add(4);
//         numbers.add(5);

        
//         System.out.println(numbers.toString());

//     numbers.forEach(number ->{
//      //   System.out.println(number * 2);

//      numbers.set(numbers.indexOf(number), number * 2);
//     });
        
//         System.out.println(numbers.toString());


//         numbers.remove(Integer.valueOf(3));

//         System.out.println(numbers.toString());
        
//         numbers.clear();
        
//         System.out.println(numbers.toString());
        
//     }
// }







// // import java.util.Arrays;

// // class tuts2 {
// //     public static void main(String[] args){
// //          char vowel[] = new char[5];

// //          vowel[0] = 'i';
// //          vowel[1] = 'o';
// //          vowel[2] = 'u';
// //          vowel[3] = 'e';
// //          vowel[4] = 'a';
  
// //       System.out.println(Arrays.toString(vowel));
// //       Arrays.sort(vowel);
// //       System.out.println(Arrays.toString(vowel));

// // //Array Tricks

// //       char key ='e';
// //       int foundIndex = Arrays.binarySearch(vowel, key);
// //       System.out.println(foundIndex);
      
// //       Arrays.fill(vowel,'x');
// //       System.out.println(Arrays.toString(vowel));
// //     }
    
// // }
